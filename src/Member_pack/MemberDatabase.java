package Member_pack;

import java.io.*;
import java.util.ArrayList;

public class MemberDatabase {
    private ArrayList<Member> records;
    private String filename;
    int index;

    public MemberDatabase(String filename) {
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

    public Member createRecordForm(String line) {
        String[] parts = line.split(",");
        return new Member(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
    }

    public ArrayList<Member> returnAllRecords() {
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
        if (exists)
            return true;
        else
            return false;
    }

    public Member getRecord(String key) {
        if (contains(key))
            return records.get(index);
        else
            return null;
    }

    public void insertRecord(Member record) {
        if (contains(record.getSearchKey())) {
            System.out.println("member already exsists !");
        } else {
            records.add(record);
        }
    }

    public void deleteRecord(String key) {
        if (contains(key)) {
            records.remove(index);
            savetoFile();
        } else
            System.out.println("member doesn't exsist !");

    }

    public void savetoFile() {
        try {
            FileWriter writer = new FileWriter(filename);
            for (int i = 0; i < records.size(); i++)
                writer.write(records.get(i).lineRepresentation() + System.lineSeparator());
            writer.close();
            System.out.println("Changes have been saved");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
