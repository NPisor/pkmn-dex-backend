package com.pkmndex.backendservice.Models;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Value;

import com.hexadevlabs.gpt4all.LLModel;

import io.github.namankhurpia.DAO.DAOImpl;
import io.github.namankhurpia.Pojo.Vision.Content;
import io.github.namankhurpia.Pojo.Vision.ImageUrl;
import io.github.namankhurpia.Pojo.Vision.MessageList;
import io.github.namankhurpia.Pojo.Vision.VisionApiRequest;
import io.github.namankhurpia.Pojo.Vision.VisionApiResponse;
import io.github.namankhurpia.Service.EasyopenaiService;
import lombok.Data;
import net.coobird.thumbnailator.Thumbnails;

@Data
public class GPTRequest {

    private String prompt;

    @Value("${GPT_API_KEY}")
    private String key;
   

    public String sendRequest(String url) throws IOException {
        byte[] imageBytes = java.util.Base64.getDecoder().decode(url.replace("\n", ""));
        ByteArrayInputStream bis = new ByteArrayInputStream(imageBytes);
        BufferedImage image = ImageIO.read(bis);
        ImageIO.write(image, "jpg", new File("image.jpg"));      
        File imageFile = new File("image.jpg");
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        BufferedImage bufferedImage = ImageIO.read(imageFile);
        ImageIO.write(bufferedImage, "jpg", baos);
        byte[] img = baos.toByteArray();
        String imageBase64 = Base64.getEncoder().encodeToString(img);

        EasyopenaiService obj = new EasyopenaiService(new DAOImpl());
        VisionApiRequest request = new VisionApiRequest();

        Content content1 = new Content();
        content1.setText("Categorize this image into one of these categories: cave, forest, grassland, mountain, rare, rough-terrain, sea, urban, waters-edge. " +
        "Please respond only with the name of the habitat. The text following this sentence is a Base64 encoded image.");
        content1.setType("text");
        Content content2 = new Content();
        content2.setType("text");
        content2.setText(imageBase64);
        ArrayList<Content> contents = new ArrayList<>();
        contents.add(content1);
        contents.add(content2);

        MessageList messageList = new MessageList();   
        messageList.setRole("user");
        messageList.setContent(contents); 
        ArrayList<MessageList> messageLists = new ArrayList<>();
        messageLists.add(messageList);

        request.setModel("gpt-4-vision-preview");
        request.setMaxTokens(200);
        request.setMessages(messageLists);

        VisionApiResponse response = obj.visionAPI("", request);

        return response.getChoices().get(0).getSystemMessage().getContent();

    }

}
