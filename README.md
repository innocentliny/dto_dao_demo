# DTO 與 DAO 的簡易說明
工作中常用到 DTO (data transfer object) 與 DAO (data access object)，
用簡單的例子，
記錄用法與差異。

### Scenario
後端 API 常遇到 API 規格或欄位變更，從資料庫查出來的欄位或資料，不應該因此而要改來改去。

### The demo
這個簡易範例僅用於理解 DTO 與 DAO 的用途，正式環境的場景會比較複雜，需隨機應變。  
另外，DTO 也不一定要自己實作，有其他方式可以依不同場景運用，例如：
* MapStruct
* Spring Data 的 projection interfaces
  ```java
  // 定義介面
  public interface UserProjection {
    String getUsername();
    String getEmail();
  
    @Value("#{target.firstName + ' ' + target.lastName}") 
    String getFullName();
  }
  ```
  ```java
  // repository 查詢
  public interface UserRepository extends JpaRepository<User, Long> {
    List<UserProjection> findByActiveTrue();
  }
  ```
