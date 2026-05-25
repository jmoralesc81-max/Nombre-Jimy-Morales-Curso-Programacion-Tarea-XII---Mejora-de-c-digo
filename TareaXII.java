import java.util.Scanner;

class Student {

    int studentId;
    String fullName;
    String career;
    int semester;
    double gpa;
    int skillScore;

    public Student(int studentId,
                   String fullName,
                   String career,
                   int semester,
                   double gpa,
                   int skillScore) {

        this.studentId = studentId;
        this.fullName = fullName;
        this.career = career;
        this.semester = semester;
        this.gpa = gpa;
        this.skillScore = skillScore;
    }
}

class Nodo {

    Student data;
    Nodo izquierda;
    Nodo derecha;
    int altura;

    public Nodo(Student data) {

        this.data = data;
        this.altura = 1;
    }
}

public class TareaXII {

    static int totalNodos = 0;
    static boolean insertado = false;

    // ================= ALTURA =================

    static int obtenerAltura(Nodo nodo) {

        if (nodo == null) {
            return 0;
        }

        return nodo.altura;
    }

    // ================= BALANCE =================

    static int obtenerBalance(Nodo nodo) {

        if (nodo == null) {
            return 0;
        }

        return obtenerAltura(nodo.izquierda)
                - obtenerAltura(nodo.derecha);
    }

    // ================= COMPARACION =================

    static boolean menor(Student a, Student b) {

        if (a.skillScore == b.skillScore) {

            return a.studentId < b.studentId;
        }

        return a.skillScore < b.skillScore;
    }

    // ================= ROTACION DERECHA =================

    static Nodo rotarDerecha(Nodo y) {

        Nodo x = y.izquierda;
        Nodo temp = x.derecha;

        x.derecha = y;
        y.izquierda = temp;

        y.altura = Math.max(
                obtenerAltura(y.izquierda),
                obtenerAltura(y.derecha)
        ) + 1;

        x.altura = Math.max(
                obtenerAltura(x.izquierda),
                obtenerAltura(x.derecha)
        ) + 1;

        return x;
    }

    // ================= ROTACION IZQUIERDA =================

    static Nodo rotarIzquierda(Nodo x) {

        Nodo y = x.derecha;
        Nodo temp = y.izquierda;

        y.izquierda = x;
        x.derecha = temp;

        x.altura = Math.max(
                obtenerAltura(x.izquierda),
                obtenerAltura(x.derecha)
        ) + 1;

        y.altura = Math.max(
                obtenerAltura(y.izquierda),
                obtenerAltura(y.derecha)
        ) + 1;

        return y;
    }

    // ================= INSERTAR =================

    static Nodo insertar(Nodo nodo, Student s) {

        if (nodo == null) {

            insertado = true;
            totalNodos++;

            return new Nodo(s);
        }

        if (menor(s, nodo.data)) {

            nodo.izquierda = insertar(nodo.izquierda, s);

        } else if (menor(nodo.data, s)) {

            nodo.derecha = insertar(nodo.derecha, s);

        } else {

            insertado = false;
            return nodo;
        }

        nodo.altura = 1 + Math.max(
                obtenerAltura(nodo.izquierda),
                obtenerAltura(nodo.derecha)
        );

        int balance = obtenerBalance(nodo);

        // LL
        if (balance > 1 &&
                menor(s, nodo.izquierda.data)) {

            return rotarDerecha(nodo);
        }

        // RR
        if (balance < -1 &&
                menor(nodo.derecha.data, s)) {

            return rotarIzquierda(nodo);
        }

        // LR
        if (balance > 1 &&
                menor(nodo.izquierda.data, s)) {

            nodo.izquierda =
                    rotarIzquierda(nodo.izquierda);

            return rotarDerecha(nodo);
        }

        // RL
        if (balance < -1 &&
                menor(s, nodo.derecha.data)) {

            nodo.derecha =
                    rotarDerecha(nodo.derecha);

            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    // ================= RANKING =================

    static void ranking(Nodo raiz) {

        if (raiz != null) {

            ranking(raiz.derecha);

            System.out.println(
                    raiz.data.fullName
                    + " | Score: "
                    + raiz.data.skillScore
            );

            ranking(raiz.izquierda);
        }
    }

    // ================= BUSCAR =================

    static boolean buscar(Nodo raiz, int skill) {

        if (raiz == null) {

            return false;
        }

        if (skill == raiz.data.skillScore) {

            System.out.println("\n===== ESTUDIANTE ENCONTRADO =====");

            System.out.println(
                    "Nombre: "
                    + raiz.data.fullName
            );

            System.out.println(
                    "Carrera: "
                    + raiz.data.career
            );

            System.out.println(
                    "Semestre: "
                    + raiz.data.semester
            );

            System.out.println(
                    "GPA: "
                    + raiz.data.gpa
            );

            return true;
        }

        if (skill < raiz.data.skillScore) {

            return buscar(raiz.izquierda, skill);
        }

        return buscar(raiz.derecha, skill);
    }

    // ================= PREORDEN =================

    static void preOrden(Nodo raiz) {

        if (raiz != null) {

            System.out.println(
                    raiz.data.fullName
                    + " (" + raiz.data.skillScore + ")"
            );

            preOrden(raiz.izquierda);
            preOrden(raiz.derecha);
        }
    }

    // ================= POSTORDEN =================

    static void postOrden(Nodo raiz) {

        if (raiz != null) {

            postOrden(raiz.izquierda);
            postOrden(raiz.derecha);

            System.out.println(
                    raiz.data.fullName
                    + " (" + raiz.data.skillScore + ")"
            );
        }
    }

    // ================= ESTADISTICAS =================

    static void estadisticas(Nodo raiz) {

        System.out.println("\n===== ESTADISTICAS AVL =====");

        System.out.println(
                "Cantidad de nodos: " + totalNodos
        );

        System.out.println(
                "Altura del arbol: "
                + obtenerAltura(raiz)
        );

        System.out.println(
                "Balance de la raiz: "
                + obtenerBalance(raiz)
        );
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Nodo raiz = null;

        int opcion;

        do {

            System.out.println("\n===== MENU AVL =====");

            System.out.println(
                    "Nombre: Jimy Aroldo Morales Carranza\n"
            );

            System.out.println("1. Insertar estudiante");
            System.out.println("2. Mostrar ranking");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Mostrar estadisticas");
            System.out.println("5. Mostrar PreOrden");
            System.out.println("6. Mostrar PostOrden");
            System.out.println("0. Salir");

            System.out.print("\nSeleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    sc.nextLine();

                    System.out.println(
                            "\n===== NUEVO ESTUDIANTE ====="
                    );

                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();

                    System.out.print("Carrera: ");
                    String carrera = sc.nextLine();

                    System.out.print("Semestre: ");
                    int semestre = sc.nextInt();

                    System.out.print("GPA: ");
                    double gpa = sc.nextDouble();

                    System.out.print("Skill Score: ");
                    int score = sc.nextInt();

                    Student s = new Student(
                            id,
                            nombre,
                            carrera,
                            semestre,
                            gpa,
                            score
                    );

                    insertado = false;

                    raiz = insertar(raiz, s);

                    if (insertado) {

                        System.out.println(
                                "\nEstudiante insertado correctamente."
                        );

                    } else {

                        System.out.println(
                                "\nEstudiante duplicado."
                        );
                    }

                    break;

                case 2:

                    if (raiz == null) {

                        System.out.println(
                                "\nEl arbol esta vacio."
                        );

                    } else {

                        System.out.println(
                                "\n===== RANKING ACADEMICO ====="
                        );

                        ranking(raiz);
                    }

                    break;

                case 3:

                    if (raiz == null) {

                        System.out.println(
                                "\nEl arbol esta vacio."
                        );

                        break;
                    }

                    System.out.print(
                            "\nIngrese skill_score a buscar: "
                    );

                    int buscar = sc.nextInt();

                    boolean encontrado =
                            buscar(raiz, buscar);

                    if (!encontrado) {

                        System.out.println(
                                "\nNo se encontro el estudiante."
                        );
                    }

                    break;

                case 4:

                    if (raiz == null) {

                        System.out.println(
                                "\nEl arbol esta vacio."
                        );

                    } else {

                        estadisticas(raiz);
                    }

                    break;

                case 5:

                    if (raiz == null) {

                        System.out.println(
                                "\nEl arbol esta vacio."
                        );

                    } else {

                        System.out.println(
                                "\n===== PREORDEN ====="
                        );

                        preOrden(raiz);
                    }

                    break;

                case 6:

                    if (raiz == null) {

                        System.out.println(
                                "\nEl arbol esta vacio."
                        );

                    } else {

                        System.out.println(
                                "\n===== POSTORDEN ====="
                        );

                        postOrden(raiz);
                    }

                    break;

                case 0:

                    System.out.println(
                            "\nPrograma finalizado."
                    );

                    break;

                default:

                    System.out.println(
                            "\nOpcion invalida."
                    );
            }

        } while (opcion != 0);

        sc.close();
    }
}