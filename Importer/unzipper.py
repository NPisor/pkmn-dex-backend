import os
import zipfile

# Set the directory containing the ZIP archives
archives_dir = 'E:\\Pokemon Models\\PokemonZips'
# Set the root directory where you want to extract the ZIP contents
root_output_dir = 'E:\\Pokemon Models\\UnzippedPokemon'

fbx_to_convert = 'E:\\Pokemon Models\\UnzippedPokemon\\FBXToConvert'

fbx_args = ['/sffFBX', '/dffFBX']

fbx_converter_path = 'C:\\Users\\ranso\\Downloads\\fbx-conv.exe'


def unzip_archives(archives_directory, output_directory):
    # Ensure the output directory exists
    if not os.path.exists(output_directory):
        os.makedirs(output_directory)

    # Iterate through all files in the archives directory
    for filename in os.listdir(archives_directory):
        if filename.endswith('.zip'):
            # Construct the full file path
            zip_path = os.path.join(archives_directory, filename)
            print(f'Unzipping: {zip_path}')

            # Open the ZIP file
            with zipfile.ZipFile(zip_path, 'r') as zip_ref:
                # Extract its contents into the output directory
                for member in zip_ref.namelist():
                    if member.count('/') == 2 and member.endswith('/'):
                        # Determine the named folder (e.g., "Bulbasaur")
                        named_folder = member.split('/')[1]
                        # Destination path for the named folder
                        dest_path = os.path.join(output_directory, named_folder)
                        # Extract only if the folder hasn't been extracted already
                        if not os.path.exists(dest_path):
                            print(f'Extracting: {member} to {dest_path}')
                            # Extract the specific folder to the output directory
                            extract_specific_folder(zip_ref, member, dest_path)
                print(f'Extracted to {output_directory}')



def extract_specific_folder(zip_ref, folder_name, dest_path):
    # Ensure the destination path exists
    if not os.path.exists(dest_path):
        os.makedirs(dest_path)
    # Extract each file in the specific folder
    for file in zip_ref.namelist():
        print(f'Files Found: {file}')
        if file.endswith('.FBX'):
            zip_ref.extract(file, fbx_to_convert)
            print(f'Extracting: {file} to {fbx_to_convert}')
            # Convert the FBX file to a binary FBX file          
        if file.startswith(folder_name):
            zip_ref.extract(file, dest_path)


if __name__ == '__main__':
    unzip_archives(archives_dir, root_output_dir)