# Java-FullStack
Terminal commands:
```
javac classname.java
java classname
```

Java application is platform independent, but it runs on JVM which itself is platform dependent.

Java code -> JavaC (Compiler) -> byte code -> JVM (looks for main method and is a part of JRE and JRE is part of JDK)

obj in java is reference variable

Objects are in stacks here which are part of heap memory.

Exceptions are runtime errors.

Strings are immutable, and they are a object. When a string is manipulated only the address is changed, original string (object) is comstant

String Buffers & String Builders -> Mutable String
String Buffer & String Builder difference: String Buffer is Thread safe, but string builder is not.

Static variables are shared by all objects. You change attribute of one object, it will reflect on other objects as well. Hence static variables are preferred be accessed by class name.

this keyword is used to refer to thew current object.

Constructor is used to set default values (or pass default values for parameterised constructor) for objects.

Multiple Inheritance is not supported in Java.

Object calls constructor of both - child and parent class, because super() method is present by default.

"package tools" -> puts the classes in folder
"import tools.classname -> imports the packages to outer classes.

Make methods but not variables (unless you want) as public to be accessed outside the package.
Private variables can be accesed only inside the same class (not outside even if package is same)
Default is accessible only in the same package.
Protected can be used in same package + only sub-classes of outside package.

Overloading -> Compile time polymorphism.
Overriding -> Run time polymorphism.

final variable -> constants
final class -> inheritance not possible
final method -> method overriding not possible

Java is not purely Object Oriented Programming since it uses primitive types with fixed size (int, float, etc.), and they are not Objects with heap memory storage. Wrapper classes make them a object framework (int -> Integer , char -> Character)

Abstract class can have both - abstract methods and normal methods.

Interface is like a class where all methods are by default public abstract. All variables in Interface are final and static hence they need to be initialized.
All methods of Interface need to be defined by class or else it becomes abstract class by default.

enum Status is a class and running, pending, failed, success are objects and NAMED CONSTANTS.