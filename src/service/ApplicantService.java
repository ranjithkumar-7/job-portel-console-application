package service;

import model.Applicant;
import model.User;
import utils.IdGenerator;
import utils.Validator;

import java.util.List;


public class ApplicantService implements AuthService {
    private final DataStore store = DataStore.getInstance();

    public String register(String name, String email, String phone, String password, String skills) {
        if (!Validator.isNotEmpty(name)) return "ERROR: Name cannot be empty.";
        if (!Validator.isValidEmail(email)) return "ERROR: Invalid email format.";
        if (!Validator.isValidPhone(phone)) return "ERROR: Phone number must be exactly 10 digits.";
        if (!Validator.isValidPassword(password)) return "ERROR: Password must be at least 6 characters and contain letters and digits.";
        if (store.getEmailIndex().containsKey(email)) return "ERROR: Email already registered.";

        String id = IdGenerator.nextApplicantId();
        Applicant applicant = new Applicant(id, name, email, phone, password, skills);
        store.getApplicants().add(applicant);
        store.getEmailIndex().put(email, applicant);
        return "SUCCESS: Registration successful! Your Applicant ID is " + id;
    }

    @Override
    public User login(String email, String password) {
        User user = store.getEmailIndex().get(email);
        if (user instanceof Applicant && user.getPassword().equals(password)) {
            store.getActiveSessions().put(email, user);
            return user;
        }
        return null;
    }

    @Override
    public void logout(String email) {
        store.getActiveSessions().remove(email);
    }

    
    public boolean editProfile(Applicant applicant, String name, String phone, String skills) {
        boolean updated = false;
        if (Validator.isNotEmpty(name)) { applicant.setName(name); updated = true; }
        if (Validator.isValidPhone(phone)) { applicant.setPhone(phone); updated = true; }
        if (Validator.isNotEmpty(skills)) { applicant.setSkills(skills); updated = true; }
        return updated;
    }

    public List<Applicant> getAllApplicants() { return store.getApplicants(); }
}
