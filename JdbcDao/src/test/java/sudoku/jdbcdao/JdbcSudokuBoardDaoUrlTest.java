package sudoku.jdbcdao;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;


class JdbcSudokuBoardDaoUrlTest {

    @Test
    void emptyUrlThrowsIllegalArgumentException() {
        
        //The test passes if IllegalArgumentException is thrown
        //and fails if the constructor accepts the empty URL.
        assertThrows(IllegalArgumentException.class, () -> new JdbcSudokuBoardDao(""));
    }
}