import java.lang.reflect.Field;
import java.util.regex.Pattern;

public class Validator {

    public static void validate(Object obj) {

        Field[] fields = obj.getClass().getDeclaredFields();

        for(Field field : fields) {

            if(field.isAnnotationPresent(EmployeeValidation.class)) {

                EmployeeValidation annotation = field.getAnnotation(EmployeeValidation.class);

                try {
                    field.setAccessible(true);
                    String value = (String) field.get(obj);

                    if(!Pattern.matches(annotation.pattern(), value)) {
                        System.out.println(field.getName() + " : " + annotation.message());
                    } else {
                        System.out.println(field.getName() + " : Valid");
                    }

                } catch(Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}