package Roles_pack;

import java.util.ArrayList;
import Trainer_Pack.*;

public class Adminrole{
    private TrainerDatabase base;

    public Adminrole() {
        base = new TrainerDatabase("Trainers.txt");
    }

    public void addTrainer(String trainerid, String name, String email, String speciality, String phoneno) {
        if (base.contains(trainerid))
            System.out.println("trainer already exists !");
        else
            base.insertRecord(new Trainer(email, name, phoneno, speciality, trainerid));
    }

    public ArrayList getListofTrainers() {
        return base.returnAllRecords();
    }

    public void removeTrainer(String key) {
        if (!base.contains(key))
            System.out.println("trainer doesn't exists !");
        else
            base.deleteRecord(key);
    }

    public void logout() {
        base.savetoFile();
    }
}