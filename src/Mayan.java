public class Mayan extends AppLanguage  {

  Mayan(String name, int numSpeakers) {
    super(name, numSpeakers, "Central America", "Subject-Verb-Object");
  }

  @Override
  public void getInfo() {
    System.out.println(this.name + " is spoken by " + this.numSpeakers + " people in " + this.regionSpoken + " and follows the word order: " + this.wordOrder);
    System.out.println("Fun Fact: " + this.name + " languages often use glottalized consonants.");
  }

}
