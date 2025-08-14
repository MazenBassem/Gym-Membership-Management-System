package Trainer_pack;
import java.io.*;
import java.util.ArrayList;

public class TrainerDatabase {
    private ArrayList<Trainer> records;
    private String filename;
    int index;

    public TrainerDatabase(String filename) {
        this.filename = filename;
        records = new ArrayList<>();
    }

    public void readFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = reader.readLine()) != null) {
                records.add(createRecordForm(line));
            }
            reader.close();
        
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Trainer createRecordForm(String line) {
        String[] parts = line.split(",");
        return new Trainer(parts[2], parts[1], parts[4], parts[3], parts[0]);
    }

    public ArrayList returnAllRecords() {
        return records;
    }

    public boolean contains(String key) {
        boolean exists = false;
        for (int i = 0; i < records.size(); i++) {
            if (key.equals(records.get(i).getSearchKey())) {
                exists = true;
                index = i;
                break;
            }
        }
            
        return exists;
    }

    public Trainer getRecord(String key) {
        if (contains(key))
            return records.get(index);
        else
            return null;
    }

    public void insertRecord(Trainer record) {
        if (contains(record.getSearchKey())) {
            System.out.println("trainer already exsists !");
        } else {
            records.add(record);
        }
    }

    public void deleteRecord(String key) {
        if (contains(key)) {
            records.remove(index);
        } else
            System.out.println("trainer doesn't exsist !");

    }

    public void savetoFile() {
        try (FileWriter writer = new FileWriter(filename)) {
            for (Trainer record : records) {
                writer.write(record.lineRepresentation() + System.lineSeparator());
            }
        } catch (IOException e) {
            throw new RuntimeException("Error saving records to file", e);
        }
    }

}
