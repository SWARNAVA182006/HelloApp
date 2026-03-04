import java.util.*;

public class Problem4_PlagiarismDetector {

    HashMap<String,Set<String>> ngrams = new HashMap<>();

    public void addDocument(String docId,String text){

        String[] words = text.split(" ");

        for(int i=0;i<words.length-4;i++){

            String gram = words[i]+" "+words[i+1]+" "+words[i+2]+" "+words[i+3]+" "+words[i+4];

            ngrams.putIfAbsent(gram,new HashSet<>());
            ngrams.get(gram).add(docId);
        }
    }

    public void check(String text){

        String[] words = text.split(" ");

        int matches=0;

        for(int i=0;i<words.length-4;i++){

            String gram = words[i]+" "+words[i+1]+" "+words[i+2]+" "+words[i+3]+" "+words[i+4];

            if(ngrams.containsKey(gram))
                matches++;
        }

        System.out.println("Matching ngrams: "+matches);
    }

    public static void main(String[] args){

        Problem4_PlagiarismDetector p = new Problem4_PlagiarismDetector();

        p.addDocument("doc1","this is a sample essay for plagiarism detection system");

        p.check("this is a sample essay for testing");
    }
}