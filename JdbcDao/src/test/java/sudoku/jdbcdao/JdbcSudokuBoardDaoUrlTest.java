package sudoku.dao;

import static org.junit.jupiter.api.Assertions.assertThrows;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import sudoku.dao.exceptions.SudokuReadException;
import sudoku.dao.models.FileSudokuBoardDao;

class FileSudokuBoardDaoMissingFileTest {

    @TempDir
    Path tempDir;

    //Create the DAO with a empty URL should fail immediately.
    //The test passes if IllegalArgumentException is thrown and fails if the constructor accepts the empty URL
    @Test
    void readMissingFileThrowsSudokuReadException() {
        FileSudokuBoardDao dao = new FileSudokuBoardDao(tempDir.toString());

        assertThrows(SudokuReadException.class, () -> dao.read("does-not-exist.ser"));
    }
}