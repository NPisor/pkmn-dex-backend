package com.pkmndex.backendservice.Models;

import java.io.IOException;
import java.util.Optional;
import java.awt.image.*;
import javax.imageio.*;
import java.io.File;
import java.io.ByteArrayInputStream;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonSerializable.Base;

import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.InvalidObjectStateException;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

@Service
public class AmazonClient {

    @Value("${amazonProperties.accessKey}")
    private String accessKey;
    @Value("${amazonProperties.secretKey}")
    private String secretKey;
    @Value("${amazonProperties.bucketName}")
    private String bucketName;

    AwsCredentials credentials = new AwsCredentials() {
        @Override
        public String accessKeyId() {
            return accessKey;
        }

        @Override
        public String secretAccessKey() {
            return secretKey;
        }
    };

    S3Client s3Client = S3Client.builder().region(Region.US_EAST_2).credentialsProvider(new AwsCredentialsProvider() {
        @Override
        public AwsCredentials resolveCredentials() {
            return credentials;
        }
    }).build();

    public String uploadImageFile(String imageUuid, String imageBytes) throws S3Exception, AwsServiceException, SdkClientException, IOException {
        PutObjectRequest request = PutObjectRequest.builder().bucket(bucketName).key(imageUuid)
                .acl(ObjectCannedACL.PUBLIC_READ).build();

        return s3Client.putObject(request, RequestBody.fromFile(buildImage(imageBytes))).eTag();
    }

    public String getImageUrl (String imageUuid) throws NoSuchKeyException, InvalidObjectStateException, S3Exception, AwsServiceException, SdkClientException, IOException {
        
        return Optional.ofNullable(s3Client.utilities().getUrl(builder -> builder.bucket(bucketName).key(imageUuid).build())).toString();
    }

    public File buildImage(String imageBytes) throws IOException {
        byte[] decodedBytes = Base64.getDecoder().decode(imageBytes);
        ByteArrayInputStream bis = new ByteArrayInputStream(decodedBytes);
        BufferedImage image = ImageIO.read(bis);
        ImageIO.write(image, "jpg", new File("image.jpg"));      
        File imageFile = new File("image.jpg");
        
        return imageFile;
    }

    

    
} 
