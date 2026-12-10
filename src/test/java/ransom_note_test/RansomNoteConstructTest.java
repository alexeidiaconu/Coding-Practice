package ransom_note_test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ransom_note.RansomNoteConstruct;

import java.util.stream.Stream;

public class RansomNoteConstructTest {
    RansomNoteConstruct magazine;


    @BeforeEach
    void setMagazine() {
        String magazineString = "aabbcccrty";
    magazine = new RansomNoteConstruct(magazineString);
    }

    @ParameterizedTest
    @MethodSource("listOfRansomNotes")
    void canBeConstructedTest(String ransomNote,boolean expected) {

        boolean result = magazine.canBeConstructed(ransomNote);
        Assertions.assertEquals(expected,result);

    }

    public static Stream<Arguments> listOfRansomNotes() {
        return Stream.of(
                Arguments.of("aaccg",false),
                Arguments.of("abbaccy",true),
                Arguments.of("cbcbcaty",true)
        );
    }
}
