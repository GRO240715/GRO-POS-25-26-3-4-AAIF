

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Die Test-Klasse AutoTest.
 *
 * @author  (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class AutoTest
{
    /**
     * Konstruktor fuer die Test-Klasse AutoTest
     */
    public AutoTest()
    {
    }

    /**
     *  Setzt das Testgerüst fuer den Test.
     *
     * Wird vor jeder Testfall-Methode aufgerufen.
     */
    @BeforeEach
    public void setUp()
    {
        //Person testPerson = new Person ("Marach", 120);
        //Auto testAuto = new Auto ("Käfer", 750);
    }
    
    @Test
    public void testDoppeltePersonThrow(){
        try{
            Person testPerson = new Person ("Marach", 120);
            Auto testAuto = new Auto ("Käfer", 750);
            testAuto.einsteigen(testPerson);
            testAuto.einsteigen(testPerson);
            fail ("Person konnte zweimal hinzugefügt werden");
        }
        catch (IllegalStateException e){
            System.out.println (e);
        }
    }
    
    @Test
    public void testNullPersonThrow(){
        try{
            Person testPerson = new Person ("", 120);
            Auto testAuto = new Auto ("Käfer", 750);
            testAuto.einsteigen(testPerson);
            fail ("Person konnte angelegt werden");
        }
        catch (IllegalArgumentException e){
            System.out.println (e);
        }
    }

    
    /**
     * Gibt das Testgerüst wieder frei.
     *
     * Wird nach jeder Testfall-Methode aufgerufen.
     */
    @AfterEach
    public void tearDown()
    {
    }
}
