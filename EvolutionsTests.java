public class EvolutionsTests {
    private Evolutions testevol;

    public EvolutionsTests() {
        testevol = new Evolutions();
    }

    public void Evolvetest() {
        assertEquals("pidgeot", getEvolutionName(testevol));
    }

    private String getEvolutionName(Evolutions evolution) {
        try {
            java.lang.reflect.Field nameField = Evolutions.class.getDeclaredField("name");
            nameField.setAccessible(true);
            Object name = nameField.get(evolution);
            return name == null ? null : name.toString();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError("Evolution isnt recorded, try another one lol", e);
        }
    }

    private void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}