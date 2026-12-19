# How the JVM runs MediTrack

The JDK supplies javac, java, jar and javadoc. javac compiles the package tree to class files containing bytecode. The runtime includes the JVM and standard libraries. A Java 21 build needs a compatible runtime on each host.

The launcher reads the JAR manifest and invokes Main.main. Class loaders locate classes as needed. Linking verifies bytecode and prepares static fields. Initialization creates the shared Scanner before the menu runs. HotSpot can interpret bytecode and compile frequently executed methods to native code using its JIT compiler.

Each call from Main through AppointmentService.book to DataStore.add creates a thread stack frame with local variables and an operand stack. The Clinic object graph lives on the heap. HotSpot stores class metadata in native metaspace. Returning from book removes its frame while the store keeps the visit reachable.

Garbage collection reclaims unreachable objects such as discarded list snapshots. Cancelled visits remain reachable for schedule history. Try-with-resources closes streams deterministically. Serialization lets a new JVM reconstruct saved state after exit.

## Observe locally

    javap -classpath build -c com.airtribe.meditrack.service.AppointmentService
    java -Xlog:class+load=info,gc -cp build com.airtribe.meditrack.test.TestRunner

Look for method calls in the disassembly and class origins in the log. A short test may finish without a collection.
