import java.lang.reflect.Field;

public class Cat {

    private void printAnimalFieldsValus(Animal animal, boolean before) {
        Field[] fields = animal.getClass().getDeclaredFields();
        System.out.println("Поля екземпляра класу " + ( (before) ?"до" : "после" ) + " модифікації значень");
        for (final Field field : fields) {
            field.setAccessible(true);

            try {
                String value = String.valueOf(field.get(animal));
                System.out.println(field.getName().concat(" = ").concat(value));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println();
    }

    public void doTask() {
        try {
            Animal animal = new Animal("White", 12445L, "Murzik");

            System.out.println();
            printAnimalFieldsValus(animal, true);

            Class<? extends Animal> clazz = animal.getClass();

            Field fieldId = clazz.getDeclaredField("id");
            fieldId.setAccessible(true);
            fieldId.set(animal, 77777L);

            Field fieldName = clazz.getField("name");
            fieldName.setAccessible(true);
            fieldName.set(animal, "Barsik");

            Field fieldColor = clazz.getDeclaredField("color");
            fieldColor.setAccessible(true);
            fieldColor.set(animal, "Gray");

            printAnimalFieldsValus(animal, false);

        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.out.println();
            System.out.println("Помилка: під час рефлексії виникла виняткова ситуація!");
            throw new RuntimeException(e);
        }
    }
}

