import org.junit.*;
import java.time.LocalDate;


public class abonadoTest {

    static Abonado ciu;

    static int i = 0;

    @BeforeClass
    public static void antesDeTodo() {
        ciu = new Abonado("Anonimus", 1212);
        System.out.println("INGRESO de abonado del bien");
    }

    
    @AfterClass
    public static void despuesDeTodo() {
        LocalDate ayer = LocalDate.now().minusDays(1);
        System.out.println(ayer + " Modem rotos reparados, Abonados Felices");
    }

    @Before
    public void antes() {
        i++;
        System.out.println(" Test " + i + "");
    }

    @After
    public void despues() {
        System.out.println("------");
    }

    @Test
    public void testValidarPsw() {
        int contra = 123456;
        boolean resultado = ciu.validarIngreso(contra);
       
        Assert.assertTrue(resultado);
    }

    
    @Test
    public void testValidarEmail() {
        String email = "user@dominio.com";  
        boolean tieneArroba = email.contains("@");
        boolean tienePunto  = email.contains(".");
        boolean longitudOk  = email.length() < 20;

        Assert.assertTrue(tieneArroba && tienePunto && longitudOk);
    }

   
    @Test
    public void TestCambioPass() {
        String newPass = "1234";
        ciu.cambioPassword(newPass);
        Assert.assertEquals(1234, ciu.getContrasena());
    }

   
    @Test(timeout = 30)
    public void testDelay() throws InterruptedException {
        ciu.delay(45);   
    }

    
    @Test
    public void testAbonadosDiferentes() {
        Abonado c1 = new Abonado("Pedro",  9999);
        Abonado c2 = new Abonado("Maria", 8888);
        c1.abonadosDiferentes(c2);
        Assert.assertNotSame("misma persona", c1, c2);
    }
}
