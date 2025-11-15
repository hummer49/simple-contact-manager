/*
 * Contact.java
 * author: hummer49
 * 
*/
import java.util.regex.Pattern;

public class Contact {
    private String name;
    private int phoneNumber;
    private String email;
    // setters and getters
    // name
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    // phoneNumber
    public int getPhoneNumber(){
        return phoneNumber;
    }
    public void setPhoneNumber(int phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    // email
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        if(this.isValidEmail(email)){
            this.email = email;
        }else {
            System.out.println("Error: Invalid email format provided.");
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
    public String toString(){
        return String.format("Name: %s | Phone number: %d | Email: %s", this.name, this.phoneNumber, this.email);
    }
    // Constructors
    public Contact(){};
    public Contact(String name, int phoneNumber, String email){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}