package ArrayQueuePackage;

public class Main {
    public static void main(String[] args) {

        CircularArrayQueue q = new CircularArrayQueue();
            System.out.println("PRINT JOB QUEUE MANAGEMENT");
            System.out.println("==========================");
            System.out.println("\nSTEP 1");
            System.out.println("Size: " + q.size());
            System.out.println("Empty: " + q.isEmpty());

            q.dequeue();

            System.out.println("\nSTEP 2");
            q.enqueue(new Job("Ahmed", "Assignment1.docx", 5));
            q.enqueue(new Job("Ali", "Report.pdf", 3));
            q.enqueue(new Job("Hassan", "Project.docx", 10));
            q.enqueue(new Job("Omar", "Notes.pdf", 4));

            System.out.println("Size: " + q.size());
            System.out.println("Full: " + q.isFull());
            System.out.println("Capacity: " + q.getCapacity());

            // Step 3: Remove two jobs

            System.out.println("\nSTEP 3");

            q.dequeue();
            q.dequeue();

            System.out.println("Size: " + q.size());

            // Step 4: Add two more jobs

            System.out.println("\nSTEP 4");

            q.enqueue(new Job("Mohamed", "Java.docx", 6));
            q.enqueue(new Job("Abdi", "Database.pdf", 8));

            System.out.println("Size: " + q.size());
            System.out.println("Front: " + q.getFront());
            System.out.println("Rear: " + q.getRear());

            // Step 5: Add seventh job

            System.out.println("\nSTEP 5");

            q.enqueue(new Job("Yusuf", "Network.pdf", 7));

            System.out.println("Size: " + q.size());
            System.out.println("Capacity: " + q.getCapacity());

            q.displayAll();

            // Step 6: Display and remove all jobs

            System.out.println("\nSTEP 6");

            q.displayAll();

            while (!q.isEmpty()) {
                q.dequeue();
            }

            System.out.println("Size: " + q.size());
            System.out.println("Empty: " + q.isEmpty());

            // Step 7: Test expansion separately

            System.out.println("\nSTEP 7");

            CircularArrayQueue q2 = new CircularArrayQueue();

            q2.enqueue(new Job("Ahmed", "Test1.pdf", 2));
            q2.enqueue(new Job("Ali", "Test2.pdf", 3));

            System.out.println("Before expansion:");
            System.out.println("Size: " + q2.size());
            System.out.println("Capacity: " + q2.getCapacity());

            q2.expandCapacity();

            System.out.println("After expansion:");
            System.out.println("Size: " + q2.size());
            System.out.println("Capacity: " + q2.getCapacity());

            q2.displayAll();

            System.out.println("\nPROGRAM FINISHED");
        }
    }

