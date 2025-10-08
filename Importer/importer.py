import csv
import psycopg2

db_name = "postgres"
user = "postgres"
password = ""
host = "localhost"
port = "5432"

conn = psycopg2.connect(
    dbname=db_name,
    user=user,
    password=password,
    host=host,
    port=port
)

cur = conn.cursor()

def upload_pokemon(data):

    for key in data:
        pkmn_id = data[key]['id']
        pkmm_name = data[key]['identifier']
        pkmn_type = data[key]['type']
        pkmn_description = data[key]['description']
        pkmn_habitat = data[key]['habitat']
        pkmn_height = data[key]['height']
        pkmn_weight = data[key]['weight']

        insert_query = """
            INSERT INTO pkmn.pokemon_data (id, name, type, description, height, weight, environment)
            VALUES (%s, %s, %s, %s, %s, %s, %s);
            """
        values_to_insert = (pkmn_id, pkmm_name, pkmn_type, pkmn_description, pkmn_height, pkmn_weight, pkmn_habitat)

        cur.execute(insert_query, values_to_insert)
        conn.commit()
                    

def merge_data(file_1, file_2, file_3):
    types_data = {}
    habitat_data = {}
    species_data = {}

    with open('Importer\\pokemon_species.csv') as csvfile:
        readCSV = csv.reader(csvfile, delimiter=',')
        for row in readCSV:
            if row:
                if row[0] == 'id':
                    continue
                pokemon_id = int(row[0])
                habitat_id = (row[7])
                species_data[pokemon_id] = habitat_id

    with open('Importer\\pokemon_habitats.csv') as csvfile:
        readCSV = csv.reader(csvfile, delimiter=',')
        for row in readCSV:
            if row:
                if row[0] == 'id':
                    continue
                type_id = int(row[0])
                habitat_name = (row[1])
                habitat_data[type_id] = habitat_name


    with open('Importer\\types.csv') as csvfile:
        readCSV = csv.reader(csvfile, delimiter=',')
        for row in readCSV:
            if row:
                if row[0] == 'id':
                    continue
                type_id = int(row[0])
                type_name = (row[1])
                types_data[type_id] = type_name

    # Read the first CSV file and store its contents in a dictionary
    data_1 = {}
    with open(file_1, newline='') as csvfile1:
        reader = csv.DictReader(csvfile1)
        for row in reader:
            if int(row['id']) <= 151:
                row['identifier'] = row['identifier'].capitalize()  # Capitalize the 'identifier' key
                row['height'] = str(("%s ft %s in" % (round(float(row['height']) / 12), round(float(row['height']) % 12)))) if round(float(row['height']) / 12) > 0 else str("%s in" % (round(float(row['height']) % 12)))
                row['weight'] = str("%s lbs" % (round(float(row['weight']))))
                row['description'] = row.get('description', '')  # Ensure 'description' key exists
                row['type'] = row.get('type', '')
                row['habitat'] = row.get('habitat', '')
                data_1[row['id']] = row
            else:
                break

    # Read the second CSV file and merge its contents with the first one
    with open(file_2, newline='', errors="ignore") as csvfile2:
        reader = csv.DictReader(csvfile2)
        for row in reader:
            if row['species_id'] in data_1:
                if data_1[row['species_id']]['description'] == '' and row['version_id'] == '1':
                    data_1[row['species_id']]['description'] = row['flavor_text'].replace('\n', ' ').replace('\x0c', ' ').replace('Ã©', 'é').replace('Â\xad', '')
                    data_1[row['species_id']]['habitat'] = habitat_data[int(species_data[int(row['species_id'])])]

    with open(file_3, newline='') as csvfile3:
        reader = csv.DictReader(csvfile3)
        for row in reader:
            if row['pokemon_id'] in data_1:
                data_1[row['pokemon_id']]['type'] = types_data[int(row['type_id'])]
    
    
    
    return data_1


if __name__ == "__main__":
    upload_pokemon(merge_data('Importer\\pokemon.csv', 'Importer\\pokemon_species_flavor_text.csv', 'Importer\\pokemon_types.csv'))
