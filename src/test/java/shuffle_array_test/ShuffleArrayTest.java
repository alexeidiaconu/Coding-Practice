package shuffle_array_test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import shuffle_array.ShuffleArray;

import java.util.Arrays;
import java.util.stream.Stream;

public class ShuffleArrayTest {

    ShuffleArray shuffleArray;

    @ParameterizedTest
    @MethodSource("listOfElements")
    void randomShuffleArrayTest(int[] arrToTest){

        shuffleArray = new ShuffleArray(arrToTest);
        int [] result = shuffleArray.shuffledArr();

        shuffleArray.printOriginalArr();
        shuffleArray.printShuffledArr();

        System.out.println();

        Arrays.sort(arrToTest);
        Arrays.sort(result);

        Assertions.assertArrayEquals(arrToTest,result);


    }

    @ParameterizedTest
    @MethodSource("listOfElements")
    void resetArrayTest(int[] arrToTest){

        shuffleArray = new ShuffleArray(arrToTest);
        int [] result = shuffleArray.shuffledArr();

        shuffleArray.printOriginalArr();
        shuffleArray.printShuffledArr();

        System.out.println();

        result = shuffleArray.resetArr();

        Assertions.assertArrayEquals(arrToTest,result);


    }

    static Stream<Arguments> listOfElements() {

        return Stream.of(
                Arguments.of((Object) new int[]{1, 2, 3, 4}),
                Arguments.of((Object) new int[]{1, 3, 5, 7, 9}),
                Arguments.of((Object) new int[]{2, 4, 6, 8, 10, 12}
                ));

    }
}
