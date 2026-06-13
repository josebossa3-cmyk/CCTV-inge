import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import org.junit.Assert;

import java.util.Arrays;


@RunWith(value = Parameterized.class)
public class parameterABOTest {

    
    private static String email;
    private static String arroba;
    private static String punto;

    
    private String emailParam;
    private String arrobaParam;
    private String puntoParam;

   
    public parameterABOTest(String emailParam, String arrobaParam, String puntoParam) {
        this.emailParam  = emailParam;
        this.arrobaParam = arrobaParam;
        this.puntoParam  = puntoParam;
    }

    @Parameters
    public static Iterable<Object[]> tomarDatos() {
        return Arrays.asList(new Object[][] { 
            { "user@dominio.com","@",  "." },   
            { "sinArrobaDominio","", "." },   
        });
    }

   
    @Test
    public void testValidarEmail() {
        boolean tieneArroba = emailParam.contains("@");
        boolean tienePunto  = emailParam.contains(".");
        boolean longitudOk  = emailParam.length() < 20;

        Assert.assertTrue(tieneArroba && tienePunto && longitudOk);
    }
}
