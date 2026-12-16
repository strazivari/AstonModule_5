1\ Татьяна Тяглова 
City; City.Builder
CityValidator
CitySortField


|Класс или интерфейс | Конструктор или метод | Вход| Выход | Действие и ошибки | Добавил|
|Класс или интерфейс | Конструктор или метод | Вход| Выход | Действие и ошибки | Добавил|
|---|---|---|---|---|---|
|`model.City`|`getName()`|``|`String - название города`||В.Ахметов - нужны для реализации FileOutput.formatCity|
|`model.City`|`getPopulation()`||`int - численность населения.`||В.Ахметов - нужны для реализации FileOutput.formatCity|
|`model.City`|`getFoundationYear()`||`int -  год основания. Отрицательное значение означает год до нашей эры. 0 - ошибка`||В.Ахметов - нужны для реализации FileOutput.formatCity|
|`model.City`|`City(String, int, int)`|название, население, год|-|Конструктор private. Создать объект напрямую нельзя — только через Builder. Ошибок нет, данные уже проверены|Тяглова Т.А.|
|`model.City`|`builder()`|-|`Builder`|Статический метод, точка входа в паттерн Builder|Тяглова Т.А.|
|`model.City`|`getFoundedYear()`|-|`int`|Псевдоним getFoundationYear(), совместимость с CONTRACT.md|Тяглова Т.А.|
|`model.City`|`equals(Object)`|объект для сравнения|`boolean`|Сравнивает по всем трём полям. Нужен для подсчёта вхождений города|Тяглова Т.А.|
|`model.City`|`hashCode()`|-|`int`|Согласован с equals (Objects.hash)|Тяглова Т.А.|
|`model.City`|`toString()`|-|`String`|Читаемое представление города для вывода в меню и файл|Тяглова Т.А.|
|`model.City.Builder`|`name(String)`|`String`|`Builder`|Запоминает значение, возвращает this (цепочка). Проверка — позже, в build()|Тяглова Т.А.|
|`model.City.Builder`|`population(int)`|`int`|`Builder`|Хранит как Integer: null означает «поле не задано»|Тяглова Т.А.|
|`model.City.Builder`|`foundedYear(int)`|`int`|`Builder`|Хранит как Integer|Тяглова Т.А.|
|`model.City.Builder`|`foundationYear(int)`|`int`|`Builder`|Псевдоним foundedYear(), совместимость с CONTRACT.md|Тяглова Т.А.|
|`model.City.Builder`|`build()`|-|`City`|1) population не указано → IllegalArgumentException; 2) foundedYear не указано → IllegalArgumentException; 3) вызывает CityValidator.validate(); 4) обрезает пробелы названия (strip()). Некорректный объект не создаётся|Тяглова Т.А.|
|`CityValidator`|`CityValidator()`|-|-|Конструктор private — утилитарный класс, экземпляры создавать нельзя|Тяглова Т.А.|
|`CityValidator`|`validate(String, int, int)`|название, население, год|`void`|Выбрасывает IllegalArgumentException: название null/пустое; содержит «;» или перенос строки; население отрицательное; год = 0; год больше текущего (Year.now())|Тяглова Т.А.|


2\ Владислав Ахметов
CustomArrayList<T>
ConcurrentCounter<T>
FileOutputService

|Класс или интерфейс | Конструктор или метод | Вход| Выход | Действие и ошибки | Добавил|
|---|---|---|---|---|---|
|`collection.CustomArrayList<T>`|`CustomArrayList()`|``|`Новый пустой CustomArrayList<T>, совместимый с List<T>.`|``|Владелец|
|`collection.CustomArrayList<T>`|`add(element)`|`T element — элемент для добавления.`|`boolean — true после добавления.`|`Добавляет элемент в конец списка.`|Владелец|
|`collection.CustomArrayList<T>`|`get(index)`|`int index — индекс существующего элемента с нуля.`|`T — элемент по указанному индексу.`|`Недопустимый индекс вызывает IndexOutOfBoundsException.`|Владелец|
|`collection.CustomArrayList<T>`|`set(index, element)`|`int index - индекс существующего элемента с нуля 'T element'- новое значение.`|`T — предыдущее значение на этой позиции.`|`Заменяет элемент. Недопустимый индекс вызывает IndexOutOfBoundsException.`|Владелец|
|`collection.CustomArrayList<T>`|`size()`|``|`int — текущее количество элементов.`|``|Владелец|
|`searchConcurrentCounter<T>`|`ConcurrentCounter()`|``|`Новый ConcurrentCounter<T>.`|``|Владелец|
|`searchConcurrentCounter<T>`|`count(data, target)`|`List<T> data - список для подсчета 'T target' - исходный элемент`|`long — число совпадений. Для пустого списка или при отсутствии совпадений возвращает 0.`|`Читает копию элементов и сравнивает их через Objects.equals. Для нескольких элементов использует как минимум два рабочих потока. При прерывании восстанавливает флаг прерывания и выбрасывает IllegalStateException.`|Владелец|
|`output.FileOutputService`|`FileOutputService()`|``|`Новый FileOutputService.`|``|Владелец|
|`output.FileOutputService`|`append(data, path)`|`List<City> data — города в порядке, в котором их нужно записать. 'Path path' — путь к файлу для списка`|`void`|`Дописывает города в конец файла в UTF-8. Создаёт файл при его отсутствии. При необходимости начинает запись с новой строки. Ошибка записи передаётся как IOException.`|Владелец|
|`output.FileOutputService`|`appendCount(target, count, path)`|`City target — искомый город. 'long count' — число совпадений, не меньше 0. 'Path path' — путь к отдельному файлу для результатов.`|`void`|`Дописывает строку результата в UTF-8. Создаёт файл при его отсутствии. Ошибка записи передаётся как IOException, отрицательный count вызывает IllegalArgumentException.`|Владелец|
||||||Владелец|

3\ Игорь Надькин


|Класс или интерфейс | Конструктор или метод | Вход| Выход | Действие и ошибки | Добавил|
|---|---|---|---|---|---|
|||||||
|||||||
|||||||
|||||||
|||||||
|||||||
|||||||
|||||||
|||||||
|||||||
|||||||

4\ Дмитрий Козин


|Класс или интерфейс | Конструктор или метод | Вход| Выход | Действие и ошибки | Добавил|
|---|---|---|---|---|---|
|`sorting.SortStrategy`|`sort(cities, comparator)`|`CustomArrayList<City> cities — список городов, Comparator<City> comparator — правило сравнения|`void`|`Контракт стратегии сортировки. Сортирует переданный список на месте (in-place).`|Владелец|
|`sorting.DefaultSortStrategy`|`DefaultSortStrategy()`|``|`Новый объект DefaultSortStrategy`|``|Владелец|
|`sorting.DefaultSortStrategy`|`sort(cities, comparator)`|`CustomArrayList<City> cities — список городов, Comparator<City> comparator — правило сравнения|`void`|`Выполняет базовую сортировку всего списка по переданному компаратору. Если список или компаратор null, либо размер <= 1 — ничего не делает.`|Владелец|
|`sorting.EvenSortStrategy`|`EvenSortStrategy()`|``|`Новый объект EvenSortStrategy`|``|Владелец|
|`sorting.EvenSortStrategy`|`sort(cities, comparator)`|`CustomArrayList<City> cities — список городов, Comparator<City> comparator — правило сравнения|`void`|`Сортирует только города с чётным значением населения (population % 2 == 0) по переданному компаратору. Города с нечётным населением остаются на исходных позициях.`|Владелец|
|`sorting.SortContext`|`SortContext(strategy)`|`SortStrategy strategy — выбранная стратегия сортировки|`Новый объект SortContext`|`Инициализирует контекст с заданной стратегией.`|Владелец|
|`sorting.SortContext`|`setStrategy(strategy)`|`SortStrategy strategy — новая стратегия сортировки|`void`|`Позволяет сменить стратегию сортировки на лету.`|Владелец|
|`sorting.SortContext`|`sort(cities, comparator)`|`CustomArrayList<City> cities — список городов, Comparator<City> comparator — правило сравнения|`void`|`Запускает сортировку текущей стратегией. Если strategy == null — ничего не делает.`|Владелец|
|`sorting.SortingAlgorithm`|`selectionSort(cities, comparator)`|`CustomArrayList<City> cities — список городов, Comparator<City> comparator — правило сравнения|`void`|`Статический метод сортировки выбором (in-place). Если список или компаратор null, либо размер <= 1 — ничего не делает.`|Владелец|

5\ Игорь Хайрутдинов


|Класс или интерфейс | Конструктор или метод | Вход| Выход | Действие и ошибки | Добавил|
|---|---|---|---|---|---|
|`Main`|`main()`|``|`void`|`Создаёт объект класса ConsoleMenu и вызывает у него метод run()`|Владелец|
|`ui.ConsoleMenu`|`ConsoleMenu()`|``|`Новый объект ConsoleMenu`|``|Владелец|
|`ui.ConsoleMenu`|`run()`|``|`void`|`Выводит список вариантов выбора действия для пользователя. Если вариант набран некорректно, список вариантов выводится вновь для текущего выбора. После того, как пользователь введёт все необходимые данные, вызываются соответствующие действию и введённым данным методы других классов.`|Владелец|
|`ui.ConsoleMenu.CountResult`|`CountResult()`|`long n - количество совпадений в коллекции, City c - город.`|`Новый объект ConsoleMenu.CountResult`|``|Владелец|
|`ui.ConsoleMenu.CountResult`|`getNumOfMatches()`|``|`long numOfMatches - количество совпадений по поиску`|`Выводит количество найденных совпадений по городу в коллекции для записи в файл.`|Владелец|
|`ui.ConsoleMenu.CountResult`|`getCity()`|``|`City - город`|`Выводит город, который искали ранее, для записи в файл вместе с количеством совпадений.`|Владелец|
