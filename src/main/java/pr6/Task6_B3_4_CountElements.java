package pr6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/*
 * Блок 3, Задание 4.
 * countElements(Collection<?>): количество элементов.
 * Тест: ArrayList, HashSet, LinkedList.
 *
 * Collection<?> — общий родитель List, Set, Queue.
 * Работаем только с size() — тип элементов не важен.
 */
public class Task6_B3_4_CountElements {

    public static int countElements(Collection<?> collection) {
        return collection.size();
    }

    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>(List.of("a", "b", "c"));
        HashSet<Integer> hashSet = new HashSet<>(List.of(1, 2, 3, 4, 5));
        LinkedList<Double> linkedList = new LinkedList<>(List.of(1.1, 2.2));

        IO.println("ArrayList: " + countElements(arrayList));
        IO.println("HashSet:   " + countElements(hashSet));
        IO.println("LinkedList:" + countElements(linkedList));
    }
}

/*
Считает элементы в любой коллекции: ArrayList, HashSet, LinkedList.

Что важно понять

Collection<?> — общий родитель List, Set, Queue. Принимает любую коллекцию.
Работаем только с size() — тип элементов не важен.
Collection без ? (raw) даёт предупреждения и отключает проверки — не используем.
Аналогия

«Посчитай, сколько людей в комнате».
Не важно, кто именно — мужчины, женщины, дети. Просто size()
 */