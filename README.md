# Базовые задачи на Java: условия, циклы, строки и массивы

## Структура
- `src/Utils.java` — парсер массивов и поиск с допуском
- `src/Task01_MinOfTwo.java` — минимум из двух чисел (if)
- `src/Task02_EvenOrOdd.java` — чётное/нечётное
- `src/Task03_Sum1ToN.java` — сумма 1..N (формула)
- `src/Task04_MultiplicationTable.java` — таблица умножения N (1..10)
- `src/Task05_Factorial.java` — факториал N (BigInteger)
- `src/Task06_CountVowels.java` — количество гласных (рус+англ)
- `src/Task07_ReverseString.java` — разворот строки
- `src/Task08_MaxInArray.java` — максимум в массиве
- `src/Task09_SumArray.java` — сумма элементов массива
- `src/Task10_FindInArray.java` — поиск X в массиве

## Компиляция и запуск (JDK 11+)
В командной строке из корня проекта:
```bash
# Компилируем всё сразу
javac -encoding UTF-8 src/*.java

# Запуск отдельной задачи
java -cp src Task01_MinOfTwo
java -cp src Task02_EvenOrOdd
java -cp src Task03_Sum1ToN
java -cp src Task04_MultiplicationTable
java -cp src Task05_Factorial
java -cp src Task06_CountVowels
java -cp src Task07_ReverseString
java -cp src Task08_MaxInArray
java -cp src Task09_SumArray
java -cp src Task10_FindInArray
```

## Примечания
- Ввод — через стандартный ввод (консоль), вывод — в стандартный вывод.
- Для массивов допускается ввод с пробелами **или** запятыми: `1 2 3` или `1, 2, 3`.
- Поиск X использует небольшой допуск `1e-9` для сравнения чисел с плавающей точкой.
