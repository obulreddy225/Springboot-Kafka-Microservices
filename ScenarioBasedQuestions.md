🔥 1️⃣ End-to-End Scenario (VERY COMMON)
Question
Design an Order Processing system using Kafka.

Answer
Order Service → Producer → sends OrderCreated event
Kafka Topic → order_topics
Consumers:
Stock Service → reduce inventory
Email Service → send confirmation
Payment Service → process payment
✅ Key points:
Event-driven architecture
Decoupled services
Asynchronous communication

🔥 2️⃣ Scenario: Consumer not receiving messages
Question
Producer is sending messages but consumer is not receiving. What will you check?

Answer
Topic name correct?
Consumer group configured?
Broker running?
Offset issue (latest vs earliest)
Deserializer mismatch

“I would debug step by step: first verify producer is sending successfully,
then check if messages are present in the topic using console consumer. 
Next, I’d validate consumer configs like group id, offset reset, and 
deserialization. I’d also check if offsets are already committed, partition 
assignment, and consumer lag. Finally, I’d verify broker health and any errors in logs.”

🔥 3️⃣ Scenario: Consumer reading old messages again
Question
Why is consumer re-reading old messages?

Answer
New consumer group → offset starts from beginning
Offset not committed
auto-offset-reset=earliest

🔥 4️⃣ Scenario: Multiple consumers but only one receiving messages
Question
You have 3 consumers but only 1 is receiving messages. Why?

Answer
Only 1 partition in topic
Kafka rule:
Partitions ≥ Consumers for parallelism

🔥 5️⃣ Scenario: High latency in message processing
Question
Messages are delayed. What will you do?

Answer
Increase partitions
Tune:
linger.ms
batch.size
Check consumer lag

🔥 6️⃣ Scenario: Consumer lag increasing
Question
What is consumer lag and how do you fix it?

Answer
Lag = difference between latest offset - consumer offset
Fix:
Increase consumers
Increase partitions
Optimize processing logic

🔥 7️⃣ Scenario: Message ordering requirement
Question
How to ensure order of events?

Answer
Use same key
Send to same partition

🔥 8️⃣ Scenario: Duplicate message processing
Question
Consumer is processing duplicate messages. Why?

Answer
At-least-once delivery
Offset commit failure
Retry mechanism
Fix:
Idempotent processing
Store processed IDs

🔥 9️⃣ Scenario: Kafka broker failure
Question
What happens if broker goes down?

Answer
Another replica becomes leader
Producer/consumer automatically reconnect

🔥 🔟 Scenario: Need to replay messages
Question
How do you reprocess old messages?

Answer
Change consumer group
OR
Reset offset to 0

🔥 1️⃣1️⃣ Scenario: Large number of events
Question
How do you handle millions of messages per second?

Answer
Increase partitions
Use batching
Enable compression
Scale consumers

🔥 1️⃣2️⃣ Scenario: Data consistency across services
Question
How to maintain consistency in distributed system?

Answer
Use event-driven architecture
Ensure idempotent consumers
Use event versioning

🔥 1️⃣3️⃣ Scenario: Message schema change
Question
What if event structure changes?

Answer
Use Schema Registry
Maintain backward compatibility

🔥 1️⃣4️⃣ Scenario: Topic has multiple partitions
Question
How messages are distributed?

Answer
Based on key hashing
Without key → round robin

🔥 1️⃣5️⃣ Scenario: Consumer crashes
Question
What happens if consumer crashes?

Answer
Kafka reassigns partitions to another consumer
Consumer resumes from last committed offset

🔥 1️⃣6️⃣ Scenario: Need multiple systems to consume same data
Question
How will multiple services consume same event?

Answer
Use different consumer groups

🔥 1️⃣7️⃣ Scenario: Real-time notifications
Question
How Kafka helps in real-time notifications?

Answer
Producer sends event
Consumers receive instantly
Enables real-time processing

🔥 1️⃣8️⃣ Scenario: Exactly-once processing
Question
How do you ensure no duplicates?

Answer
Idempotent producer
Transactional producer
Idempotent consumer logic

🔥 1️⃣9️⃣ Scenario: Kafka vs REST
Question
Why Kafka instead of REST?

Answer
Async communication
Decoupled services
Better scalability

🔥 2️⃣0️⃣ Scenario: Partition rebalancing
Question
What happens during rebalance?

Answer
Kafka reassigns partitions
Temporary pause in consumption
Happens when:
Consumer joins/leaves
Topic partitions change