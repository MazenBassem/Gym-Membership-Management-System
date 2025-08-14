import java.time.LocalDate;
import java.util.ArrayList;

public class MemberClassRegistrationDatabase extends Database{
    private ArrayList<MemberClassRegistration> records;
    private String filename;

    public MemberClassRegistrationDatabase(String filename){
        super(filename);
        this.filename = filename;
        this.records = new ArrayList<>();
    }

    // Description: Takes a comma-separated string (line) and returns a Registration object created from the data in the string.
    public MemberClassRegistration createRecordFrom (String line){
        String[] parts = line.split(",");
        return new MemberClassRegistration(parts[0],parts[1],LocalDate.parse(parts[2].replaceAll("\\s+", "")),parts[3]);
    }
    

    @Override
    protected String getSearchKey(Object record) {
        return ((MemberClassRegistration) record).getSearchKey(); // Return the search key
    }

    @Override
    protected String lineRepresentation(Object record) {
        return ((MemberClassRegistration) record).lineRepresentation(); // Return the string representation
    }
    

}

