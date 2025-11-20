/*
 * Contact.java
 * author: hummer49
 * 
*/
import java.util.regex.Pattern;

public class Contact {
    private String name;
    private String phoneNumber;
    private String email;
    // setters and getters
    // name
    public String getName(){
        return name;
    }
    public void setName(String name){
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Error: name cannot be empty");
        }else{
            this.name = name.trim();
        }
    }
    // phoneNumber
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
        if(this.isValidPhoneNumber(phoneNumber)){
            this.phoneNumber = phoneNumber;
        }else {
            // System.out.println("Error: Invalid email format provided.");
            throw new IllegalArgumentException("Error: Invalid phone number format provided.");
        }
    }
    // email
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        if(this.isValidEmail(email)){
            this.email = email;
        }else {
            // System.out.println("Error: Invalid email format provided.");
            throw new IllegalArgumentException("Error: Invalid email format provided.");
        }
    }
    // methods
    public boolean isValidEmail(String email){
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if(email == null){
            return false;
        }
        return email.matches(emailRegex);
    }
    public boolean isValidPhoneNumber(String phoneNumber){
        String phoneNumberRegex = "^(\\+?)([0-9\\s]{1,})$";
        if(phoneNumber == null){
            return false;
        }
        return phoneNumber.matches(phoneNumberRegex);
    }
    @Override
    public String toString(){
        return String.format("Name: %s | Phone number: %s | Email: %s", this.name, this.phoneNumber, this.email);
    }
    // Constructors
    public Contact(){};
    public Contact(String name, String phoneNumber, String email){
        // this.name = name;
        setName(name);
        // this.phoneNumber = phoneNumber;
        setPhoneNumber(phoneNumber);
        // this.email = email;
        setEmail(email);
    }
}