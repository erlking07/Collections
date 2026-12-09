
//34567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890

/**
 * Represents a character in a show.
 *
 * @author Mr. Murphy
 * @version December 2025
 */
public class ShowCharacter implements Comparable<ShowCharacter>
{
    private String firstName;
    private String lastName;
    private String showTitle;
    private String actorName;
    
    /**
     * Constructs a ShowCharacter.
     * 
     * @param firstName character's first name
     * @param lastName character's last name
     * @param showTitle title of the show
     * @param actorName actor that played the character
     */
    @Override
    public int compareTo(ShowCharacter charecter) {
       if(this.lastName.compareTo(charecter.getLastName()) != 0) {
           return this.lastName.compareTo(charecter.getLastName());
       }else {
           return this.firstName.compareTo(charecter.getFirstName());
       }
    }
    public ShowCharacter(String firstName, String lastName, String showTitle, String actorName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.showTitle = showTitle;
        this.actorName = actorName;
    }
    public String getLastName() {
        return this.lastName;
    }
    public String getFirstName() {
        return this.firstName;
    }
    /**
     * Returns a string representing a ShowCharacter.
     * 
     * @return string representing a ShowCharacter
     */
    public String toString() {
        return firstName + " " + lastName + " in " + showTitle + ", played by " + actorName;
    }
}