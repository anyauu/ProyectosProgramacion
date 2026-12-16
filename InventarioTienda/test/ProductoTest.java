import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertArrayEquals;

public class ProductoTest {

    @Test
    void ordenaDeMayorAMenor() {

        int[] array = { 40, 95, 10, 70, 55 };
        Ranking.ordenar(array);
        assertArrayEquals(new int[] { 95, 70, 55, 40, 10 }, array);
    }

}
