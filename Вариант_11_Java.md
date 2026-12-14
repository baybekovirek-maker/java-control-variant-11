# Контрольная работа по Java - вариант 11

## Часть A. Короткие вопросы

### A1

```text
3345
12
195c
```

В первой строке `1 + 2` вычисляется как сумма чисел, затем начинается конкатенация со строкой. Во второй строке пустая строка сразу переводит операции `+` в конкатенацию. В третьей строке символы складываются как числа: `97 + 98 = 195`, после чего добавляется строка `"c"`.

### A2

Класс не компилируется. Статический метод `add` обращается к нестатическому полю `balance`. Метод следует сделать нестатическим:

```java
void add(int x) {
    balance += x;
    total += x;
}
```

### A3

Ошибки: нельзя создать объект абстрактного класса `Shape`; класс `Circle` не реализует абстрактный метод `area()`.

```java
class Circle extends Shape {
    double r = 1;

    @Override
    double area() {
        return Math.PI * r * r;
    }
}

// В main:
Shape c = new Circle();
```

### A4

Будет выведено:

```text
finally
```

`withdraw` выбрасывает `IllegalArgumentException`, а блок `catch` перехватывает только `ArithmeticException`. Поэтому строки `after` и `end` не выполняются, а исключение продолжает распространяться после выполнения `finally`.

### A5

Строка 1 не компилируется, поскольку в параметрах типа нельзя использовать примитивы. Нужно написать `List<Integer>`.

В строке 3 значение `int` автоматически преобразуется в `Integer`. В строке 4 значение `Integer` преобразуется в `int`. Для обобщённых типов Java требует тип-обёртку `Integer`.

### A6

```text
true
false
```

`equals(Point)` является перегрузкой, а не переопределением `equals(Object)`. Поэтому прямой вызов возвращает `true`, но `List.contains` использует `equals(Object)` и не считает объекты равными.

```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Point)) return false;
    Point other = (Point) obj;
    return x == other.x && y == other.y;
}

@Override
public int hashCode() {
    return 31 * x + y;
}
```

### A7

```text
book cup pen 
```

`reversed()` разворачивает порядок компаратора. Список сортируется по цене от большей к меньшей.

### A8

Будет выведено:

```text
true Ufa
false none
```

Затем `b.get()` выбросит `NoSuchElementException`, так как `b` пустой. `orElse` возвращает запасное значение для пустого `Optional`, а `get` в этом случае вызывает исключение.

## Часть B. Найдите и исправьте ошибки

### 1. Счётчик выданных книг

`issued` объявлен `static`, поэтому общий для всех библиотек. По условию счётчик должен принадлежать объекту `Library`.

```java
private int issued;
```

### 2. Проверка остатка при выдаче

Если книги нет в `stock`, `get` возвращает `null`, который нельзя присвоить переменной типа `int` без ошибки при распаковке. Проверка также должна запрещать выдачу при остатке `0`.

```java
void issue(String title) {
    Integer left = stock.get(title);
    if (left == null || left <= 0) {
        throw new IllegalStateException("Нет в наличии: " + title);
    }
    stock.put(title, left - 1);
    issued++;
}
```

### 3. Отрицательное число экземпляров

`addBook` позволяет добавить отрицательное количество экземпляров. Проверка не позволяет нарушить остаток.

```java
void addBook(String title, int copies) {
    if (copies < 0) {
        throw new IllegalArgumentException("Количество не может быть отрицательным");
    }
    stock.put(title, stock.getOrDefault(title, 0) + copies);
}
```
