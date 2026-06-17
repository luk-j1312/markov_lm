public class MarkovLM {

    //  instance variable for order k of model
    private int k;

    //  instance variable for symbol table that stores
    //  given string, which maps to a specific character
    //  that maps to frequency
    private ST<String, ST<Character, Integer>> dict;


    // creates a Markov model of order k based on the specified text
    public MarkovLM(String text, int k) {
        this.k = k;
        int len = text.length();   //  this. ?
        dict = new ST<>();     //  this. ?
        String full = text + text.substring(0, k);

        for (int i = 0; i < len; i++) {
            char c = full.charAt(i + k);
            String kgram = full.substring(i, i + k);
            if (!dict.contains(kgram)) dict.put(kgram, new ST<Character, Integer>());
            ST<Character, Integer> freq = dict.get(kgram);
            if (!freq.contains(c)) freq.put(c, 1);
            else freq.put(c, freq.get(c) + 1);
        }
    }

    // returns the order of the model (also known as k)
    public int order() {
        return k;
    }

    // returns a String representation of the model (more info below)
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (String kgram : dict.keys()) {
            StringBuilder print = new StringBuilder(kgram).append(": ");
            ST<Character, Integer> fr = dict.get(kgram);
            for (char c : fr.keys()) {
                print.append(c).append(" ").append(fr.get(c)).append(" ");
            }
            result.append(print).append("\n");
        }

        return result.toString();
    }

    // returns the # of times 'kgram' appeared in the input text
    public int freq(String kgram) {
        if (kgram.length() != k) {
            throw new IllegalArgumentException("k-gram length " + k + " is invalid.");
        }

        if (!dict.contains(kgram)) {
            return 0;
        }

        ST<Character, Integer> fr = dict.get(kgram);
        int total = 0;
        for (char key : fr.keys()) {
            total += fr.get(key);
        }

        return total;
    }

    // returns the # of times 'c' followed 'kgram' in the input text
    public int freq(String kgram, char c) {
        if (kgram.length() != order()) {
            throw new IllegalArgumentException("k-gram length " + k + " is invalid.");
        }
        if (!dict.contains(kgram)) return 0;
        if (dict.get(kgram).contains(c)) return (dict.get(kgram)).get(c);
        else return 0;
    }

    // returns a character, chosen with weight proportional to the
    // number of times each character followed 'kgram' in the input text
    public char predictNext(String kgram) {
        if (kgram.length() != order()) {
            throw new IllegalArgumentException("k-gram length " + k + " is invalid.");
        }
        if (!dict.contains(kgram)) {
            throw new IllegalArgumentException("k-gram could not be found.");
        }

        ST<Character, Integer> fr = dict.get(kgram);
        int n = fr.size();
        char[] chars = new char[n];
        int[] frequencies = new int[n];
        int i = 0;

        for (char c : fr.keys()) {
            chars[i] = c;
            frequencies[i] = fr.get(c);
            i++;
        }
        int index = StdRandom.discrete(frequencies);
        return chars[index];
    }

    // tests all instance methods to make sure they're working as expected
    public static void main(String[] args) {
        String text1 = "banana";
        MarkovLM model1 = new MarkovLM(text1, 2);
        StdOut.println("freq(\"an\", 'a')    = " + model1.freq("an", 'a'));
        StdOut.println("freq(\"na\", 'b')    = " + model1.freq("na", 'b'));
        StdOut.println("freq(\"na\", 'a')    = " + model1.freq("na", 'a'));
        StdOut.println("freq(\"na\")         = " + model1.freq("na"));
        StdOut.println();

        String text3 = "one fish two fish red fish blue fish";
        MarkovLM model3 = new MarkovLM(text3, 4);
        StdOut.println("freq(\"ish \", 'r') = " + model3.freq("ish ", 'r'));
        StdOut.println("freq(\"ish \", 'x') = " + model3.freq("ish ", 'x'));
        StdOut.println("freq(\"ish \")      = " + model3.freq("ish "));
        StdOut.println("freq(\"tuna\")      = " + model3.freq("tuna"));

        StdOut.println();
        StdOut.println("ANOTHER EXAMPLE BELOW:");
        StdOut.println();

        String sample = "omonoononomonnooonnnoomoomononoonoonmmoommnoon"
                + "omnmoonmnonononnmoonmnmoonoo";
        int kTest = 3;
        MarkovLM testLM = new MarkovLM(sample, kTest);

        StdOut.println("Order: " + testLM.order());
        StdOut.println("Written out: ");
        StdOut.println(testLM.toString());
        StdOut.println("Frequency of substring moo: " + testLM.freq("moo"));
        StdOut.println("The letter m appears "
                               + testLM.freq("ono", 'm') + " times after ono");
        StdOut.println("The letter n appears "
                               + testLM.freq("ono", 'n') + " times after ono");
        StdOut.println("The letter o appears "
                               + testLM.freq("ono", 'o') + " times after ono");

        StdOut.println("2500 predictions for the substring moo:");
        int freqM = 0, freqN = 0, freqO = 0;
        for (int i = 0; i < 2500; i++) {
            char predict = testLM.predictNext("moo");
            StdOut.print(predict + " ");
            if (predict == 'm') freqM++;
            else if (predict == 'n') freqN++;
            else if (predict == 'o') freqO++;
        }
        StdOut.println();
        StdOut.println((double) freqM / 2500 * 100);
        double result = (double) freqN / 2500 * 100;
        StdOut.println("The cow jumped over the moon " + result + "% "
                               + "of the time. Get it?");
        StdOut.println((double) freqO / 2500 * 100);
    }
}
