public class Tibetan extends AppLanguage {

    Tibetan(String name, int numSpeakers) {
        super(name, numSpeakers, "Tibet and surrounding regions", "Subject-Object-Verb");
        if (name.contains("Chinese")) {
            this.wordOrder = "Subject-Verb-Object";
        }
    }

}
