public class Chat126 {

    //  MarkovLM client that simulates t - k transitions,
    //  starting with the first k characters from an input
    //  text and printing t characters
    public static void main(String[] args) {
        int k = Integer.parseInt(args[0]);
        int t = Integer.parseInt(args[1]);
        String text = StdIn.readAll();
        MarkovLM chat = new MarkovLM(text, k);

        String current;
        if (k == 0) current = "";
        else current = text.substring(0, k);
        StdOut.print(current);
        for (int i = 0; i < t - k; i++) {
            char next = chat.predictNext(current);
            StdOut.print(next);
            if (k > 0) current = current.substring(1) + next;
        }
        StdOut.println();
    }
}
