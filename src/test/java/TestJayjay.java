import org.junit.jupiter.api.*;

public class TestJayjay {

    @BeforeAll
    public static void BeforeAll() {
        System.out.println("Diekseskusi ketika Before All");
    }

    @AfterAll
    public static void AfterAll() {
        System.out.println("Diekseskusi ketika After All");
    }

    @BeforeEach
    public void BeforeEach() {
        System.out.println("Diekseskusi ketika Before Each");
    }

    @AfterEach
    public void AfterEach() {
        System.out.println("Diekseskusi ketika After Each");
    }
    @Test
    public void testPenjumlahan() {
        System.out.println("Diekseskusi dalam test penjumlahan");
        Assertions.assertEquals(7, 4+3);
    }

    @Test
    public void testPengurangan() {
        System.out.println("Diekseskusi dalam test pengurangan");
        Assertions.assertEquals(7, 20 - 13);
    }

    @Test
    public void testPerkalian() {
        System.out.println("Diekseskusi dalam test perkalian");
        Assertions.assertEquals(4, 2 * 2);
    }

    @Test
    public void testPembagian() {
        System.out.println("Diekseskusi dalam test pembagian");
        Assertions.assertEquals(5, 10 / 2);
    }

}
