package shuffle_array;

import java.util.Arrays;
import java.util.Random;

public class ShuffleArray {
    int [] originalArr;
    int [] shuffledArr;

    public ShuffleArray(int[] initArr){

        originalArr = Arrays.copyOf(initArr, initArr.length);
        shuffledArr = Arrays.copyOf(initArr, initArr.length);
    }

    public int [] resetArr() {
        this.shuffledArr = Arrays.copyOf(originalArr,originalArr.length);
        return this.shuffledArr;
    }

    public void switchElements(int baseIndex, int randomIndex) {
        int temp;

        temp = this.shuffledArr[baseIndex];
        this.shuffledArr[baseIndex] = this.shuffledArr[randomIndex];
        this.shuffledArr[randomIndex] = temp;
    }

    public int [] shuffledArr(){
        Random random = new Random();
        this.shuffledArr = Arrays.copyOf(originalArr, originalArr.length);

        for (int i = this.shuffledArr.length - 1; i > 0; i--) {

            int randomIndex = random.nextInt(i+1);

            switchElements(i,randomIndex);

        }

        return this.shuffledArr;
    }

    public void printShuffledArr() {

        int [] arrayToPrint = this.shuffledArr;

        System.out.println("Shuffled Array: ");

        for (int i = 0; i < arrayToPrint.length - 1; i++) {
            System.out.print(arrayToPrint[i] + ", ");
        }
        System.out.println(arrayToPrint[arrayToPrint.length - 1]);
    }

    public void printOriginalArr() {


        System.out.println("Original Array: ");

        int [] arrayToPrint = this.originalArr;

        for (int i = 0; i < arrayToPrint.length - 1; i++) {
            System.out.print(arrayToPrint[i] + ", ");
        }
        System.out.println(arrayToPrint[arrayToPrint.length - 1]);
    }
}

