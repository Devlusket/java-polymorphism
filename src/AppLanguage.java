public class AppLanguage {

    protected String name;
    protected int numSpeakers;
    protected String regionSpoken;
    protected String wordOrder;

    public AppLanguage(String name, int numSpeakers, String regionSpoken, String wordOrder) {
        this.name = name;
        this.numSpeakers = numSpeakers;
        this.regionSpoken = regionSpoken;
        this.wordOrder = wordOrder;
    }

    public void getInfo(){
        System.out.println(this.name + " is spoken by " + this.numSpeakers + " people in " + this.regionSpoken + " and follows the word order: " + this.wordOrder);
        System.out.println("The language follows the word order: " + this.wordOrder);
    }


    public static void main(String[] args){
        AppLanguage spanish = new AppLanguage("Spanish", 580000000, "Spain and Latin America", "Subject-Verb-Object");
        spanish.getInfo();

        Mayan quiche = new Mayan("K'iche'", 2000000);
        quiche.getInfo();

        Tibetan ChineseTibetan = new Tibetan("Chinese Tibetan", 1000000);
        ChineseTibetan.getInfo();

    }
}
