public class BankUserInfo {

    protected String firstName;
    protected String lastName;
    private int age;

    public BankUserInfo(int age, String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        if (age < 18) {
            System.err.println("Your age is younger of required.");
            System.exit(0);
        } else {
            this.age = age;
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

}