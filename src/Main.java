import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    private static BoardDAO boardDAO = new BoardDAO();
    private static ColumnDAO columnDAO = new ColumnDAO();
    private static CardDAO cardDAO = new CardDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Gerenciador de Boards de Tarefas!");
        mainMenu();
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("1. Gerenciar Boards");
            System.out.println("2. Sair");
            System.out.print("Escolha uma opção: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    boardMenu();
                    break;
                case "2":
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void boardMenu() {
        while (true) {
            System.out.println("\n--- Gerenciar Boards ---");
            System.out.println("1. Criar novo Board");
            System.out.println("2. Listar Boards existentes");
            System.out.println("3. Acessar um Board");
            System.out.println("4. Excluir um Board");
            System.out.println("5. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    createNewBoard();
                    break;
                case "2":
                    listBoards();
                    break;
                case "3":
                    accessBoard();
                    break;
                case "4":
                    deleteBoard();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void createNewBoard() {
        System.out.print("Digite o nome do novo board: ");
        String boardName = scanner.nextLine();
        Board newBoard = new Board(boardName);
        boardDAO.save(newBoard);
    }

    private static void listBoards() {
        System.out.println("\n--- Boards Existentes ---");
        List<Board> boards = boardDAO.findAll();

        if (boards.isEmpty()) {
            System.out.println("Nenhum board encontrado.");
        } else {
            for (Board board : boards) {
                System.out.println("ID: " + board.getId() + " - Nome: " + board.getName());
            }
        }
    }

    private static void deleteBoard() {
        System.out.print("Digite o ID do board que deseja excluir: ");
        try {
            int boardId = scanner.nextInt();
            scanner.nextLine(); // Consome a nova linha
            boardDAO.delete(boardId);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
        }
    }

    private static void accessBoard() {
        System.out.print("Digite o ID do board que deseja acessar: ");
        try {
            int boardId = scanner.nextInt();
            scanner.nextLine();
            // A lógica de carregar o board com as colunas e cards
            Board selectedBoard = findBoardById(boardId);
            if (selectedBoard != null) {
                columnMenu(selectedBoard);
            } else {
                System.out.println("Board não encontrado.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
        }
    }

    private static Board findBoardById(int id) {
        List<Board> boards = boardDAO.findAll();
        for (Board board : boards) {
            if (board.getId() == id) {
                return board;
            }
        }
        return null;
    }

    private static void columnMenu(Board board) {
        while (true) {
            System.out.println("\n--- Board: " + board.getName() + " ---");
            System.out.println("1. Criar Coluna");
            System.out.println("2. Listar Colunas");
            System.out.println("3. Acessar Coluna");
            System.out.println("4. Excluir Coluna");
            System.out.println("5. Voltar para Gerenciar Boards");
            System.out.print("Escolha uma opção: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    createNewColumn(board.getId());
                    break;
                case "2":
                    listColumns(board.getId());
                    break;
                case "3":
                    accessColumn(board.getId());
                    break;
                case "4":
                    deleteColumn();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void createNewColumn(int boardId) {
        System.out.print("Digite o nome da nova coluna: ");
        String columnName = scanner.nextLine();
        System.out.print("Digite o tipo (e.g., 'todo', 'doing', 'done'): ");
        String columnType = scanner.nextLine();
        System.out.print("Digite a ordem da coluna (e.g., 1, 2, 3): ");
        try {
            int columnOrder = scanner.nextInt();
            scanner.nextLine();
            Column newColumn = new Column(0, columnName, columnType, boardId, columnOrder);
            columnDAO.save(newColumn);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
        }
    }

    private static void listColumns(int boardId) {
        System.out.println("\n--- Colunas do Board ---");
        List<Column> columns = columnDAO.findByBoardId(boardId);
        if (columns.isEmpty()) {
            System.out.println("Nenhuma coluna encontrada para este board.");
        } else {
            for (Column column : columns) {
                System.out.println("ID: " + column.getId() + " | Nome: " + column.getName() + " | Ordem: " + column.getColumnOrder());
            }
        }
    }

    private static void deleteColumn() {
        System.out.print("Digite o ID da coluna que deseja excluir: ");
        try {
            int columnId = scanner.nextInt();
            scanner.nextLine();
            columnDAO.delete(columnId);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
        }
    }

    private static void accessColumn(int boardId) {
        System.out.print("Digite o ID da coluna que deseja acessar: ");
        try {
            int columnId = scanner.nextInt();
            scanner.nextLine();
            // Lógica para carregar a coluna e ir para o menu de cards
            Column selectedColumn = findColumnById(columnId, boardId);
            if (selectedColumn != null) {
                cardMenu(selectedColumn);
            } else {
                System.out.println("Coluna não encontrada.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
        }
    }

    private static Column findColumnById(int columnId, int boardId) {
        List<Column> columns = columnDAO.findByBoardId(boardId);
        for (Column column : columns) {
            if (column.getId() == columnId) {
                return column;
            }
        }
        return null;
    }

    private static void cardMenu(Column column) {
        while (true) {
            System.out.println("\n--- Coluna: " + column.getName() + " ---");
            System.out.println("1. Criar Card");
            System.out.println("2. Listar Cards");
            System.out.println("3. Excluir Card");
            System.out.println("4. Voltar para o Board");
            System.out.print("Escolha uma opção: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    createNewCard(column.getId());
                    break;
                case "2":
                    listCards(column.getId());
                    break;
                case "3":
                    deleteCard();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void createNewCard(int columnId) {
        System.out.print("Digite o título do novo card: ");
        String cardTitle = scanner.nextLine();
        System.out.print("Digite a descrição: ");
        String cardDescription = scanner.nextLine();
        Card newCard = new Card(0, cardTitle, cardDescription, null, false, null, columnId);
        cardDAO.save(newCard);
    }

    private static void listCards(int columnId) {
        System.out.println("\n--- Cards da Coluna ---");
        List<Card> cards = cardDAO.findByColumnId(columnId);
        if (cards.isEmpty()) {
            System.out.println("Nenhum card encontrado nesta coluna.");
        } else {
            for (Card card : cards) {
                System.out.println("ID: " + card.getId() + " | Título: " + card.getTitle() + " | Descrição: " + card.getDescription());
            }
        }
    }

    private static void deleteCard() {
        System.out.print("Digite o ID do card que deseja excluir: ");
        try {
            int cardId = scanner.nextInt();
            scanner.nextLine();
            cardDAO.delete(cardId);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
        }
    }
}