package finalproject;
import java.time.LocalDate;
import java.time.Period;


public class Patient {
    
private String patientId;
private String name;
private String phone;
private String address;
private LocalDate dateofbirth;
private String emergencyContact; 

public Patient(String patientId,String name,String phone,String address,String emergencyContact,LocalDate dateofbirth){


     if (name == null || !name.matches("[a-zA-Z ]+")) {
    throw new IllegalArgumentException("Name must contain only letters");
}
     if (phone == null || phone.isEmpty()) {
    throw new IllegalArgumentException("Phone cannot be empty");
}

for (int i = 0; i < phone.length(); i++) {
    if (!Character.isDigit(phone.charAt(i))) {
        throw new IllegalArgumentException("Phone must contain numbers only");
    }
}
if (emergencyContact == null || emergencyContact.isEmpty()) {
    throw new IllegalArgumentException("Emergency contact cannot be empty");
}

for (int i = 0; i < emergencyContact.length(); i++) {
    if (!Character.isDigit(emergencyContact.charAt(i))) {
        throw new IllegalArgumentException("Emergency contact must contain numbers only");
    }
}
     
     if (dateofbirth == null || dateofbirth.isAfter(LocalDate.now())) {
    throw new IllegalArgumentException("Invalid date of birth");
}
     
      this.patientId=patientId;
      this.name=name;
      this.phone=phone;
      this.address=address;
      this.emergencyContact=emergencyContact;
      this.dateofbirth = dateofbirth;
     
}


public int getAge() {
    return Period.between(dateofbirth, LocalDate.now()).getYears();
}



public void updateDetails(String name, String phone, String address,
                          String emergencyContact, LocalDate dateofbirth) {

    if (name == null || name.trim().isEmpty()) {
        throw new IllegalArgumentException("Invalid name");
    }

    for (int i = 0; i < name.length(); i++) {
        if (!Character.isLetter(name.charAt(i)) && name.charAt(i) != ' ') {
            throw new IllegalArgumentException("Name must contain only letters");
        }
    }

    if (phone == null || phone.isEmpty()) {
        throw new IllegalArgumentException("Invalid phone");
    }

    for (int i = 0; i < phone.length(); i++) {
        if (!Character.isDigit(phone.charAt(i))) {
            throw new IllegalArgumentException("Phone must contain numbers only");
        }
    }

    if (emergencyContact == null || emergencyContact.isEmpty()) {
        throw new IllegalArgumentException("Invalid emergency contact");
    }

    for (int i = 0; i < emergencyContact.length(); i++) {
        if (!Character.isDigit(emergencyContact.charAt(i))) {
            throw new IllegalArgumentException("Emergency contact must contain numbers only");
        }
    }

    if (dateofbirth == null || dateofbirth.isAfter(LocalDate.now())) {
        throw new IllegalArgumentException("Invalid date of birth");
    }

    this.name = name;
    this.phone = phone;
    this.address = address;
    this.emergencyContact = emergencyContact;
    this.dateofbirth = dateofbirth;
}






}
