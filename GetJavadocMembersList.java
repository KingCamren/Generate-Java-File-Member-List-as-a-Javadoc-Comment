import java.util.*;
import java.io.*;
import java.lang.reflect.*;

/**
 * Generates a class's members (i.e. fields, methods) as Javadoc comments listing all class members
 * TODO: implement division between regular, static, & abstract methods
 * TODO: split {@link #printClassMembers(Class)} into multiple methods
 * TODO: implement omitting categories if empty
 */
public class GetJavadocMembersList {    
    public static void main(String[] args) throws ClassNotFoundException, IOException {        
        Scanner cin = new Scanner(System.in);

        System.out.println("Class name format: <packageName>.<className>");
        System.out.println("Enter class or package name:");
        String targetName = cin.nextLine();

        cin.close();

        printClassMembers(Class.forName(targetName));
    }

    private static void printClassMembers(Class<?> targetClass) {
        System.out.println("/**");
        System.out.println(" * Fields:<ul>");
        for (Field field : targetClass.getDeclaredFields())
            System.out.printf(" *  <li>{@link #%s}\n", field.getName());
        System.out.println(" * </ul>");

        System.out.println(" * Constructors:<ul>");
        for (Constructor<?> constructor : targetClass.getDeclaredConstructors()) {
            System.out.printf(" *  <li>{@link #%s(", makeConcise(constructor.getName()));

            Type[] paramTypes = constructor.getParameterTypes();
            for (int i = 0; i < paramTypes.length; i++)
                System.out.printf(((i == 0) ? "%s" : ", %s"), makeConcise(paramTypes[i].getTypeName()));
            System.out.println(")");
        }
        System.out.println(" * </ul>");

        System.out.println(" * Public methods:<ul>");
        for (Method method : targetClass.getDeclaredMethods()) {
            if (Modifier.isPublic(method.getModifiers())) {
                System.out.printf(" *  <li>@link #%s(", makeConcise(method.getName()));

                Type[] paramTypes = method.getParameterTypes();
                for (int i = 0; i < paramTypes.length; i++)
                    System.out.printf(((i == 0) ? "%s" : ", %s"), makeConcise(paramTypes[i].getTypeName()));
                System.out.println(")");
            }
        }
        System.out.println(" * </ul>");

        System.out.println(" * Protected methods:<ul>");
        for (Method method : targetClass.getDeclaredMethods()) {
            if (Modifier.isProtected(method.getModifiers())) {
                System.out.printf(" *  <li>@link #%s(", makeConcise(method.getName()));

                Type[] paramTypes = method.getParameterTypes();
                for (int i = 0; i < paramTypes.length; i++)
                    System.out.printf(((i == 0) ? "%s" : ", %s"), makeConcise(paramTypes[i].getTypeName()));
                System.out.println(")");
            }
        }
        System.out.println(" * </ul>");

        System.out.println(" * Private methods:<ul>");
        for (Method method : targetClass.getDeclaredMethods()) {
            if (Modifier.isPrivate(method.getModifiers())) {
                System.out.printf(" *  <li>@link #%s(", makeConcise(method.getName()));

                Type[] paramTypes = method.getParameterTypes();
                for (int i = 0; i < paramTypes.length; i++)
                    System.out.printf(((i == 0) ? "%s" : ", %s"), makeConcise(paramTypes[i].getTypeName()));
                System.out.println(")");
            }
        }
        System.out.println(" * </ul>");
        System.out.println(" */");
    }

    private static String makeConcise(String className) {
        // remove package prefix
        className = className.substring(className.lastIndexOf('.')+1);
        // remove "throws" keywords
        if (className.lastIndexOf(')') != -1)
            className = className.substring(0, className.lastIndexOf("throws")-1);
        return className;
    }
}