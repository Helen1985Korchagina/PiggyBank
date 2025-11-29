import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
    public class PiggyBankApp {
        private static List<SavingGoal> goals = new ArrayList<>();
        private static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {
            System.out.println("Добро пожаловать в приложение \"Копилка\"!\n");

            while (true) {
                showMainMenu();
                int choice = getIntInput();
                switch (choice) {
                    case 1 -> addGoal();
                    case 2 -> viewGoals();
                    case 3 -> editGoal();
                    case 4 -> deleteGoal();
                    case 5 -> topUpGoal();
                    case 6 -> viewHistory();
                    case 0 -> {
                        System.out.println("До свидания!");
                        return;
                    }
                    default -> System.out.println("Неверный выбор. Попробуйте снова.");
                }
                System.out.println();
            }
        }

        private static void showMainMenu() {
            System.out.println("=== МЕНЮ ===");
            System.out.println("1. Добавить цель");
            System.out.println("2. Показать все цели");
            System.out.println("3. Редактировать цель");
            System.out.println("4. Удалить цель");
            System.out.println("5. Пополнить копилку");
            System.out.println("6. Просмотреть историю");
            System.out.println("0. Выйти");
            System.out.print("Выберите пункт: ");
        }

        private static void addGoal() {
            System.out.print("Введите название цели: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Название не может быть пустым.");
                return;
            }
            System.out.print("Введите целевую сумму: ");
            double target = getDoubleInput();
            if (target <= 0) {
                System.out.println("Целевая сумма должна быть больше 0.");
                return;
            }
            goals.add(new SavingGoal(name, target));
            System.out.println("✅ Цель добавлена!");
        }

        private static void viewGoals() {
            if (goals.isEmpty()) {
                System.out.println("У вас пока нет целей.");
                return;
            }
            System.out.println("\nВаши цели:");
            for (int i = 0; i < goals.size(); i++) {
                System.out.println((i + 1) + ". " + goals.get(i));
            }
        }

        private static void editGoal() {
            if (goals.isEmpty()) {
                System.out.println("Нет целей для редактирования.");
                return;
            }
            viewGoals();
            System.out.print("Выберите номер цели для редактирования: ");
            int index = getIntInput() - 1;
            if (index < 0 || index >= goals.size()) {
                System.out.println("Неверный номер.");
                return;
            }

            SavingGoal goal = goals.get(index);
            System.out.println("Редактирование: " + goal.getName());
            System.out.print("Новое название (оставьте пустым, чтобы не менять): ");
            String newName = scanner.nextLine().trim();
            if (!newName.isEmpty()) {
                goal.setName(newName);
            }

            System.out.print("Новая целевая сумма (введите 0, чтобы не менять): ");
            double newTarget = getDoubleInput();
            if (newTarget > 0) {
                goal.setTargetAmount(newTarget);
            }

            System.out.println("✅ Цель обновлена!");
        }

        private static void deleteGoal() {
            if (goals.isEmpty()) {
                System.out.println("Нет целей для удаления.");
                return;
            }
            viewGoals();
            System.out.print("Выберите номер цели для удаления: ");
            int index = getIntInput() - 1;
            if (index < 0 || index >= goals.size()) {
                System.out.println("Неверный номер.");
                return;
            }
            String name = goals.get(index).getName();
            goals.remove(index);
            System.out.println("🗑️ Цель '" + name + "' удалена.");
        }

        private static void topUpGoal() {
            if (goals.isEmpty()) {
                System.out.println("Нет целей для пополнения.");
                return;
            }
            viewGoals();
            System.out.print("Выберите цель для пополнения: ");
            int index = getIntInput() - 1;
            if (index < 0 || index >= goals.size()) {
                System.out.println("Неверный номер.");
                return;
            }

            System.out.print("Сколько добавить? ");
            double amount = getDoubleInput();
            if (amount <= 0) {
                System.out.println("Сумма должна быть положительной.");
                return;
            }

            goals.get(index).addAmount(amount);
            System.out.println("✅ Пополнение выполнено!");
        }

        private static void viewHistory() {
            if (goals.isEmpty()) {
                System.out.println("Нет целей.");
                return;
            }
            viewGoals();
            System.out.print("Выберите цель для просмотра истории: ");
            int index = getIntInput() - 1;
            if (index < 0 || index >= goals.size()) {
                System.out.println("Неверный номер.");
                return;
            }

            SavingGoal goal = goals.get(index);
            System.out.println("\nИстория изменений для: " + goal.getName());
            List<HistoryEntry> history = goal.getHistory();
            if (history.isEmpty()) {
                System.out.println("История пуста.");
            } else {
                for (HistoryEntry entry : history) {
                    System.out.println(" - " + entry);
                }
            }
        }
                private static int getIntInput() {
                    while (!scanner.hasNextInt()) {
                        System.out.print("Введите целое число: ");
                        scanner.next();
                    }
                    int value = scanner.nextInt();
                    scanner.nextLine(); // очистка буфера
                    return value;
                }

                private static double getDoubleInput() {
                    while (!scanner.hasNextDouble()) {
                        System.out.print("Введите число: ");
                        scanner.next();
                    }
                    double value = scanner.nextDouble();
                    scanner.nextLine(); // очистка буфера
                    return value;
                }
            }




