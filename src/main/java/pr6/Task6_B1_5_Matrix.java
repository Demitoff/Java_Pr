package pr6;

/*
 * Блок 1, Задание 5.
 * Matrix<T>: set/get/print для двумерной матрицы.
 * Тест: целочисленная и строковая матрицы.
 *
 * Внутри лежит Object[][], потому что new T[][] в Java не компилируется
 * (следствие стирания типов). Приведение спрятано в get().
 */
public class Task6_B1_5_Matrix {

/*
Матрица произвольного типа:
    set(row, col, value), get(row, col), print()
Внутри лежит Object[][], а не T[][].
    Почему: new T[rows][cols] не компилируется (стирание типов).
    Object[][] — стандартный обход.
В get() есть единственное приведение (T) data[row][col] с @SuppressWarnings("unchecked").
Это «доверие» компилятора: мы гарантируем, что в ячейке лежит именно T.
Проверка границ check(row, col) — чтобы не получить непонятный ArrayIndexOutOfBoundsException

 */

    static class Matrix<T> {
        private final Object[][] data;
        private final int rows;
        private final int cols;

        public Matrix(int rows, int cols) {
            if (rows <= 0 || cols <= 0) throw new IllegalArgumentException("Размеры должны быть > 0");
            this.rows = rows;
            this.cols = cols;
            this.data = new Object[rows][cols];
        }

        public void set(int row, int col, T value) {
            check(row, col);
            data[row][col] = value;
        }

        @SuppressWarnings("unchecked")
        public T get(int row, int col) {
            check(row, col);
            return (T) data[row][col];   // единственное приведение
        }

        public void print() {
            for (int r = 0; r < rows; r++) {
                StringBuilder sb = new StringBuilder();
                for (int c = 0; c < cols; c++) {
                    sb.append(data[r][c]);
                    if (c < cols - 1) sb.append("\t");
                }
                IO.println(sb.toString());
            }
        }

        private void check(int row, int col) {
            if (row < 0 || row >= rows || col < 0 || col >= cols)
                throw new IndexOutOfBoundsException("row=" + row + ", col=" + col);
        }
    }

    public static void main(String[] args) {
        Matrix<Integer> intMatrix = new Matrix<>(2, 3);
        int value = 1;
        for (int r = 0; r < 2; r++)
            for (int c = 0; c < 3; c++)
                intMatrix.set(r, c, value++);
        IO.println("Целочисленная матрица:");
        intMatrix.print();
        IO.println("get(1,2) = " + intMatrix.get(1, 2));

        Matrix<String> strMatrix = new Matrix<>(2, 2);
        strMatrix.set(0, 0, "A"); strMatrix.set(0, 1, "B");
        strMatrix.set(1, 0, "C"); strMatrix.set(1, 1, "D");
        IO.println("Строковая матрица:");
        strMatrix.print();
        IO.println("get(0,1) = " + strMatrix.get(0, 1));
    }
}