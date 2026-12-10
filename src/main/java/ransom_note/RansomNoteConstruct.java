package ransom_note;

import java.util.Arrays;

public class RansomNoteConstruct {

    int [] frequencyArr;

public RansomNoteConstruct(String magazine ) {

    this.frequencyArr = new int [26];

    for(int i = 0; i < magazine.length(); i++) {

        int index = magazine.charAt(i) - 'a';
        this.frequencyArr [index] ++;
    }

}

public boolean canBeConstructed(String ransomNote) {

    int [] currentFrequencyArr = Arrays.copyOf(this.frequencyArr, this.frequencyArr.length) ;

    for(int i = 0; i < ransomNote.length(); i++) {

        int index = ransomNote.charAt(i) - 'a';

        if (currentFrequencyArr[index] == 0) {
            return false;
        }
        currentFrequencyArr[index]--;
    }

    return true;
}



}
