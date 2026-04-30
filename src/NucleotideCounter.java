public class NucleotideCounter {

    public static void main(String[] args) {

        int countA = 0, countC = 0, countG = 0, countT = 0;

        if (args.length == 0) {
            System.out.println("Usage: java NucleotideCounter <DNA sequence>");
            System.exit(1);
        }
        String sequence = args[0].toUpperCase();
        System.out.println("Sequence: " + sequence);

        for (int i = 0; i < sequence.length(); i++) {
            char ch = sequence.charAt(i);
               if (ch != 'A' && ch != 'C' && ch != 'G' && ch != 'T') {
                   System.out.println(ch + " is invalid");
                   System.exit(1);
               }
               else {
                   if (ch == 'A') countA++;
                   else if (ch == 'C') countC++;
                   else if (ch == 'G') countG++;
                   else if (ch == 'T') countT++;
            }
        }//end for

        System.out.println("A: " + countA);
        System.out.println("T: " + countT);
        System.out.println("G: " + countG);
        System.out.println("C: " + countC);


        double gcContent = (countG + countC) / (double) sequence.length() * 100;
            System.out.println("GC content: " + String.format("%.1f", gcContent) + "%");

    }//end main

}//end NucleotideCounter
