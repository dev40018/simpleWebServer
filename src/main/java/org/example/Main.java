import java.util.concurrent.Semaphore;


/*
    first: create instance of a semaphore
    NOTE: new Semaphore(arg); arg: number of threads that are going to access a resource
 */

Semaphore semaphore = new Semaphore(3);
void main() throws InterruptedException {
    //acquire one of these permits
    semaphore.acquire(); // note: its going to throw an exception, it has blocking behavior
    System.out.println(semaphore.availablePermits()); // number of available permits decreases
}
