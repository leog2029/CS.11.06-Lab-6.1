import java.io.*;
import java.util.Scanner;

public class AdventureTime {

    /** This is the main method and it is where you will test your implementations for challengeOne, challengeTwo, etc.
     *
     * @param args
     * @throws IOException
     */
    public static void main(String[] args) throws IOException {
        System.out.println("test Challenge 1 (expected 7): " + challengeOne("testInputOneTwo.txt"));
        System.out.println("test Challenge 2 (espected 5): " + challengeTwo("testInputOneTwo.txt"));
        System.out.println("test Challenge 3 (espected 150): " + challengeThree("testInputThreeFour.txt"));
        System.out.println("test Challenge 3 (espected 900): " + challengeFour("testInputThreeFour.txt"));

        int challengeOneAnswer = challengeOne("inputOneTwo.txt");
        int challengeTwoAnswer = challengeTwo("inputOneTwo.txt");
        int challengeThreeAnswer = challengeThree("inputThreeFour.txt");
        int challengeFourAnswer = challengeFour("inputThreeFour.txt");

        System.out.println("\n--- Final Answers ----");
        System.out.println("Challenge 1: " + challengeOneAnswer);
        System.out.println("Challenge 2: " + challengeTwoAnswer);
        System.out.println("Challenge 3: " + challengeThreeAnswer);
        System.out.println("Challenge 4: " + challengeFourAnswer);

        writeFileAllAnswers(
                "AdventureTime.txt",
                challengeOneAnswer,
                challengeTwoAnswer,
                challengeThreeAnswer,
                challengeFourAnswer
        );
    }

    /** TODO 1
     *
     * Challenge 1
     *
     * @param fileName
     * @return Answer to Challenge 1
     * @throws IOException
     */
    public static int challengeOne(String fileName) throws IOException {
        int[] depths = readFile(fileName);
        int increases = 0;

        for (int i =1; i < depths.length; i++){
            if(depths[i] > depths[i-1]){
                increases++;
            }
        }
        return increases;
    }

    /** TODO 2
     *
     * Challenge 2
     *
     * @param fileName
     * @return Answer to Challenge 2
     * @throws FileNotFoundException
     */
    public static int challengeTwo(String fileName) throws FileNotFoundException {
        int[] depths = readFile(fileName);
        int increases = 0;
        for (int i =0; i<depths.length - 3; i++){
            int currentWindow = depths[i] + depths[i+1] + depths[i+2];
            int nextWindow = depths[i+1] + depths[i+2] + depths[i+3];
            if (nextWindow > currentWindow){
                increases++;
            }
        }
        return increases;
    }

    /** TODO 3
     *
     * Challenge 3
     *
     * @param fileName
     * @return Answer to Challenge 3
     * @throws FileNotFoundException
     */
    public static int challengeThree(String fileName) throws FileNotFoundException {
        String[] commands = readFileTwo(fileName);
        int horizontal = 0;
        int depth = 0;

        for (String command : commands){
            String[] parts = command.trim().split("\\s+");
            String direction = parts[0];
            int value = Integer.parseInt(parts[1]);

            switch (direction){
                case "forward":
                    horizontal += value;
                    break;
                case "down":
                    depth += value;
                    break;
                case "up":
                    depth-= value;
                    break;
            }
        }
        return horizontal * depth;
    }

    /** TODO 4
     *
     * Challenge 4
     *
     * @param filename
     * @return Answer to Challenge 4
     * @throws FileNotFoundException
     */
    public static int challengeFour(String filename) throws FileNotFoundException {
        String[] commands = readFileTwo(filename);
        int horizontal = 0;
        int depth = 0;
        int aim = 0;

        for (String command : commands) {
            String[] parts = command.trim().split("\\s+");
            String direction = parts[0];
            int value = Integer.parseInt(parts[1]);

            switch (direction){
                case "down":
                    aim+=value;
                    break;
                case "up":
                    aim -= value;
                    break;
                case "forward":
                    horizontal += value;
                    depth+= aim * value;
                    break;
            }
        }
        return horizontal * depth;
    }

    private static String[] readFileTwo (String inputFilename) throws FileNotFoundException{
        int n = countLinesInFile(inputFilename);
        String[] commands = new String[n];
        File file = new File(inputFilename);
        Scanner scanner = new Scanner (file);
        int index = 0;
        while (scanner.hasNextLine()){
            commands[index++] = scanner.nextLine();
        }
        scanner.close();
        return commands;


    }


    /** This method will write the values passed as challengeOne, challengeTwo, challengeThree, and challengeFour to a text file.
     * Do not edit this method.
     */
    private static void writeFileAllAnswers(String outPutFilename, int challengeOne, int challengeTwo, int challengeThree, int challengeFour) throws IOException {
        File file = new File(outPutFilename);
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
        bufferedWriter.write("Challenge 1: " + "\t" + challengeOne + "\n");
        bufferedWriter.write("Challenge 2: " + "\t" + challengeTwo + "\n");
        bufferedWriter.write("Challenge 3: " + "\t" + challengeThree + "\n");
        bufferedWriter.write("Challenge 4: " + "\t" + challengeFour + "\n");
        bufferedWriter.close();
    }

    /** This method will read the values in inputFilename into an array of integers, which it will return.
     * Do not edit this method.
     */
    private static int[] readFile(String inputFilename) throws FileNotFoundException {
        File file = new File(inputFilename);
        Scanner scanner = new Scanner(file);
        int numberOfLinesInFile = countLinesInFile(inputFilename);
        int[] data = new int[numberOfLinesInFile];
        int index = 0;
        while (scanner.hasNextLine()) {
            data[index++] = scanner.nextInt();
        }
        scanner.close();
        return data;
    }

    /** This method will count the number of lines in a text file, which it will return.
     * Do not edit this method.
     */
    private static int countLinesInFile(String inputFilename) throws FileNotFoundException {
        File file = new File(inputFilename);
        Scanner scanner = new Scanner(file);
        int lineCount = 0;
        while (scanner.hasNextLine()) {
            lineCount++;
            scanner.nextLine();
        }
        scanner.close();
        return lineCount;
    }

}