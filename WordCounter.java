import java.io.*;
import java.util.*;
import java.util.regex.*;


public class WordCounter {

    public static int processText(StringBuffer words, String stopword) throws TooSmallText, InvalidStopwordException{
        ArrayList<String> arrList = new ArrayList<>();
        Pattern regex = Pattern.compile("[A-Za-z0-9']+");
        Matcher matchFinder = regex.matcher(words); //regex
        while (matchFinder.find()){
            arrList.add(matchFinder.group());
        }

        int wordCount = arrList.size();


        if (wordCount < 5) {
            throw new TooSmallText("Only found " + wordCount + " words.");
        }

        if (stopword == null){
            return wordCount;
        }

        for (int i=0; i < arrList.size(); i++) {
            if (arrList.get(i).equals(stopword)) 
            {
                return i+1;
            }

        }

        throw new InvalidStopwordException("Couldn't find stopword: " + stopword);


    }



    public static StringBuffer processFile(String path) throws EmptyFileException{
    Scanner kb = new Scanner(System.in);
    boolean fileLoaded= false;
    StringBuffer result = null;
    String txtFile="";

    while (!fileLoaded){
        try {
            File f =new File(path);
            Scanner fileScanner = new Scanner(f);
            fileScanner.useDelimiter("\\Z");

            if (fileScanner.hasNext()){
                txtFile = fileScanner.next();
            }

            fileScanner.close();

            if (txtFile.length()==0) {
                throw new EmptyFileException(path + " was empty");
            }

            result = new StringBuffer(txtFile);

            fileLoaded = true;

        } 
        
        catch (FileNotFoundException e){
            if (kb.hasNextLine()){
                path = kb.nextLine();
            } 
            else {
                throw new RuntimeException("No filename provided on stdin.");
            }
            
        }



    }

    return result;

}


    public static void main(String[] args) {

    Scanner kb = new Scanner(System.in);
    String fName =args[0];
    String stopWord = null;
    int option = -1;

    if (args.length >= 2) {

        stopWord = args[1];
    }

    while (option != 1 && option != 2) {
        if (kb.hasNextLine()) {

            String input = kb.nextLine();

            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e){
                option = -1;
            }
        } 
        else {
            option = 1;
        }

    }

    StringBuffer txt;

    if (option == 1) {
        try {
            txt = processFile(fName);
        } catch (EmptyFileException e) {
            System.out.println(e);
            txt = new StringBuffer("");
        }

    } 
    else{
        txt = new StringBuffer(fName);

    }

    try{
        int count = processText(txt, stopWord);
        System.out.println("Found " + count +" words.");

    } 
    catch (InvalidStopwordException e1) {

        String newStopword = "";

        if (kb.hasNextLine()) {
            newStopword = kb.nextLine();
        }

        try {
            int count = processText(txt, newStopword);
            System.out.println("Found " + count + " words.");
        } 
        catch (InvalidStopwordException e2) {
            System.out.println(e2);
        } 

        catch (TooSmallText e3) {
            System.out.println(e3);
        }


    } 

    catch (TooSmallText e4){
        System.out.println(e4);
    }


}



}
