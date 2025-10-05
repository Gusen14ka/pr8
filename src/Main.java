
public class Main {
    public static void main(String[] args){
        // Задание 1
        /*
        decode() - стат. метод парсящий целое число из строки
        */
        System.out.println("Integer.decode(\"123\")" + Integer.decode("123")); // 123
        System.out.println("Integer.decode(\"-123\")" + Integer.decode("-123")); // -123
        System.out.println("Integer.decode(\"0x2A\")" + Integer.decode("0x2A"));   // 42 - шестнадцатеричное
        System.out.println(Integer.decode("#2A")); // 42  - альтернативный hex-префикс
        System.out.println(Integer.decode("052")); // 42 - восьмеричное

        // Аналогично для других целочисленных типов
        System.out.println(Long.decode("0x10")); // 16L
        System.out.println(Short.decode("0x7F")); // 127 (Short)
        System.out.println(Byte.decode("010")); // 8  (Byte)

        // Задание 2
        // Возвращает Boolean
        Boolean b1 = Boolean.valueOf(true);
        System.out.println("true is: " + Boolean.valueOf("true")); // true
        System.out.println("tRuE is: " + Boolean.valueOf("tRuE")); // true
        System.out.println("yes is: " + Boolean.valueOf("yes")); // false
        
        // Нежелательно
        Boolean b7 = new Boolean(true);
        Boolean b8 = new Boolean("true"); // парсит строку как valueOf

        // Автоупаковка
        Boolean b9 = false;

        // Константы
        Boolean bTrue  = Boolean.TRUE;
        Boolean bFalse = Boolean.FALSE;

        // Задание 3
        /*
        NullPointerException возникает при автораспаковке,
        Если объект-оболочка = null
        Integer n = null;
        int m = n;
        В том числе если будет сравнение (n == 0)
        То есть автораспаковка требует ненулевой ссылки
        */

        // Задание 4
        /*
        Полученный результат:
        // Сравнение ссылок:
        true
        true
        false
        // Сравнение по значению
        true
        true
        true
        / Сравнение ссылок:
        true
        true
        true
        // Сравнение по значению
        true
        true
        true

        Различие в результате System.out.println("a1==b1 " + (a1 == b1));
        Дело в IntegerCache - внутренней (private) структуре внутри класса Integer,
        которая хранит готовые объекты Integer для небольших чисел.
        Она нужна для того, чтобы:
        уменьшить количество выделений памяти и сборок мусора при частом использовании маленьких чисел;
        повысить производительность (повторное использование готовых immutable объектов вместо создания новых).
        Диапазон кэшируемых значений -128 - 127
        */
    }
}