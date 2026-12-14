# SPRING BOOT 프로젝트시작! (학번:20231405 이름: 박원빈 )

## 2주차스프링부트개발환경
index.html: 실행/수정완료
hello.html: 실행/수정완료
hello.html: 실행/과제내용추가완료
hello2.html: 실행/과제내용추가완료

<!-- <body>
    <h1>안녕하세요!</h1>
    <p th:text="${name} + '님, 방갑습니다.'"></p>
    <p th:text="'나이: ' + ${age}"></p>
    <p th:text="'오늘은 ' + ${today} + '입니다.'"></p>
    <p th:text="'날씨는 ' + ${weather}"></p>
    <p th:text="'취미는 ' + ${hobby}"></p>

    <a th:href="@{/hello}">홈페이지 메인</a> -->

    DemoController.java 에 getmapping에 추가 내용 작성

            <!-- @GetMapping("/hello2")
        public String hello2(Model model) {
            model.addAttribute("name", "홍길동");
            model.addAttribute("age", 25);
            model.addAttribute("today", "2026-09-09");
            model.addAttribute("weather", "매우 좋습니다");
            model.addAttribute("hobby", "코딩");
            return "hello2";
        } -->

## 3주차 포트폴리오 작성하기 완료
templatemo_578_first_portfolio를 사용하여 개인 템플릿 포트폴리오 작성
상단 네비게이션 바에 글씨를 수정 폰트도 수정하여 크기를 키움
기술/경험 부분을 전체적으로 수정
<!-- 외부 <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css" rel="stylesheet"> -->를 cdn 주소를 가져와서 아이콘을 추가교체하였다.
기술 상세페이지를 추가하였다.
resources 하위에폴더에 public 폴더를 생성하고 detailed_web.html를 생성하였다.
나의 4가지 영역을 수정하였다 (웹, AI, 레벨 디자인, 모델링), 각 4가지의 영역의 이미지를 교체하였다.
프로필 사진을 변경하였다.
상세 페이지를 추가하였다(detailed_AI.html, detailed_Leveldesig.html, detailed_Modeling.html).
Lighthouse 성능 분석을 해보았는데 49가 나왔다.
성능을 저하시키는 것은 Render-blocking requests (렌더링 차단 요청)과 Improve image delivery (이미지 전달 개선)이 가장 성능을 감소시키는 것이로 나타나있다.

## 4주차 데이터베이스 수정하기 완료
mysql를 설치하였다.
mysql의 spring 데이터베이스를 생성하여 데이터베이스 계정 정보를 추가하였다.
프로젝트 폴더 구조를 변경하였다.
service, repository, domain을 생성하였다.
테스트 페이지를 추가하기 위해
데이터베이스 구조를 작성하였고, 리포지토리 클래스 추가하였고, 서비스 클래스를 추가하였고, 컨트롤러 클래스를 추가하였다.
화면 출력 기능을 추가하기 위해 testdb.html를 생성하였다.
localhost:8080/testdb접속하기위해 데이터베이스에서 직접 사용자를 추가하였고 다수의 사용자를 추가하기 위해 DemoController.java을 수정하고, TestService.java을 수정했다.
Templates 폴더에 testdb.html를 오늘의 문법으로 수정하였다.
추가 실습 사용자 추가를 위해 TestDB.java에 아래의 코드를 추가하였다.
@Column(name = "age")
private Integer age;

@Column(name = "gender")
private String gender;
testdb.html를 다음과 같이 수정하였다.
<!-- <table border="1">
        <tr>
            <th>아이디</th>
            <th>이름</th>
            <th>나이</th>
            <th>성별</th>
        </tr>
        <tr th:each="user : ${users}">
            <td th:text="${user.id}"></td>
            <td th:text="${user.name}"></td>
            <td th:text="${user.age}"></td>
            <td th:text="${user.gender}"></td>
        </tr>
    </table>
</body> -->
그리고 데이터 베이스 편집기에 들어가서
UPDATE testdb SET name = '박원빈', age = 26, gender = '남' WHERE id = 1;

INSERT INTO testdb (name, age, gender) VALUES ('아저씨', 40, '남');
INSERT INTO testdb (name, age, gender) VALUES ('김영희', 30, '여');
INSERT INTO testdb (name, age, gender) VALUES ('이철수', 22, '남');

SELECT * FROM testdb;
을 추가하여 수정하였다.

## 5주차 로그인/로그아웃, 암호화완료
보안 설정을 위해 의존성 모듈 2개를 추가하였다.
로그인/로그아웃을 위한 회원을 추가하였다.
보안 설정을 위해 SecurityConfig.java를, 요청 페이지를 위해 MemberController.java를, 회원 엔티티를 위해 Member.java를, 회원 리포지토리를 위해 MemberRepository.java를, 가입 데이터를 위해 Dto 폴더에 MemberForm.java를, 회원가입 서비스를 위해 MemberService.java를 추가하였다.
회원가입 컨트롤러를 추가하기 위해 MemberController.java를 수정하였다.
로그인 연결 시큐리티에 회원 조회 방법 제공을 위해 MemberService.java를 수정하였다.
추가적으로 SecurityConfig.java를 수정하여 로그아웃을 추가하였다.
또 추가적으로 DB 비밀번호 깃허브에 업로드가 되지 않도록 수정하였다.
index.html을 기존에 있던 내 포트폴리오 내용으로 수정하였다.
로그인 상태 유지하는 로직을 개선했는데 SecurityConfig.java에
.rememberMe(remember -> remember // 4. 로그인 상태 유지
                        .key("원하는비밀키문자열")
                        .tokenValiditySeconds(60 * 60 * 24 * 7)); // 7일
을 뒤에 추가하였다. (7일 로그인 상태 유지)
비밀 번호 확인 검증을 위한 로직으로 MemberController.java에 
    public String signup(MemberForm memberForm, Model model) {
            // 비밀번호 확인 검증 (저장 로직보다 먼저)
    if (!memberForm.getPassword().equals(memberForm.getPasswordConfirm())) {
        model.addAttribute("error", "비밀번호가 일치하지 않습니다.");
        return "signup"; // DB 저장 없이 가입 화면으로 복귀 }}
로 추가 과제를 완료하였다.

## 6주차권한(ROLE) 접근제어, 관리자 페이지 분리완료
메뉴에 내 정보 + USER 배지를 추가하였다.
내 정보 페이지를 구현하기 위해 MemberService와MemberController에 코드를 추가였다.
admin 계정을 생성하였다. 그리고 데이터 테이블에서 admin 계정을 관리자 계정으로 승격하였다.
MemberService에 findAll()을 추가하고 관리자가 회원 관리를 위해 AdminController.java 을 생성하였다.
권한 변경·삭제 서비스를 추가하기 위해 MemberService.java에 코드를 추가하였다.
관리자 컨트롤러 추가를 위해 AdminController.java에 코드르 추가하였다.
관리자가 회원관리 (삭제)를 할 수 있는지 확인하였다.
하지만 /admin/members를 주소에 추가하면 회원도 관리자 권한 페이지를 사용할 수 있어
이를 방지 하기 위해 SecurityConfig.java에 URL 권한 규칙을 추가하였다.
메서드 보안을 위해 SecurityConfig.java에 @EnableMethodSecurity (@PreAuthorize 사용) 를 추가하고
MemberService.java에 @PreAuthorize("hasRole('ADMIN')")를 추가하였다.
그럼 회원이 우연히 관리자 권한 페이지를 사용하더라도 이중 잠금 처리가 되어서 회원 정보를 수정, 삭제를 할 수 없다.
관리자 자신을 보호하기 위해 MemberService.java에 import org.springframework.security.core.context.SecurityContextHolder;를 추가하고 
// 대상이 로그인한 본인이면 거부
private void checkNotMyself(Member member) {
    String me = SecurityContextHolder.getContext().getAuthentication().getName();
    if (member.getUsername().equals(me)) {
        throw new IllegalArgumentException("자기 자신의 권한 변경·삭제는 할 수 없습니다.");
    }
}
를 추가하였다. 추가적으로 changeRole과 deleteMember에 checkNotMyself(member);를 추가하였다.
MANAGER 권한 추가을 추가하기 위해 private static final List<String> ROLES = List.of("USER", "MANAGER", "ADMIN");로 변경하였고 SecurityConfig.java에 .requestMatchers("/testdb").hasAnyRole("ADMIN", "MANAGER")를 추가하였다.
회원목록 숨김은 index.html에 <li class="nav-item" sec:authorize="hasAnyRole('ADMIN','MANAGER')">으로 수정하였다.

## 7주차회원관리REST API(JSON) 완료
첫번째 Api를 추가하기 위해 컨트롤러에 MemberApiController.java를 추가하였다.
내 정보를 API에 등록하기 위해 MemberApiController.java에 코드를 추가하였다.
하지만 비밀번호까지 드대로 노출이 된다. 그래서 비밀 번호를 보호하기 위해
MemberResponse.java를 추가하여 필요한 값만 불러내도록 하였다.
Postman : API 를 호출해 보는 프로그램을 설치 및 실행하여 테스트 하였다.
API 보안 설정을 위해 SecurityConfig.java에 코드를 추가하였다.
상태 코드 응답 = 상태 코드 + 헤더 + 본문로 알 수 있다.
관리자가 API – 조회, 검사를 할 수 있도록 controller 폴더에 AdminApiController.java 를 추가하였다.
Postman에서 GET /api/admin/members를 하면 조회가 되는걸 확인 할 수 있다.
관리자가 API - 등록을 추가하기 위해 AdminApiController.java에 코드를 추가하였다.
Postman에서 POST로 회원등록을 하면 추가되는 걸 볼 수 있다.
관리자가 API - 수정 · 삭제를 하기 위해 model/dto 에 RoleRequest.java를 생성하고, MemberService.java 의 changeRole() 을 수정하고 AdminApiController.java에 코드를 추가하였다.
그럼 Postman에서 수정, 삭제, 조회를 할 수 있다.
화면에서 API 사용하기 위해 AdminController.java에 코드를 추가하였다.
그럼 홈페이지 관리자 API에서 간단하게 수정, 삭제, 변경, 조회를 할 수 있다.
회원검색, 아이디나 이름에 검색어가 들어간 회원을 DB에서 찾기 위해 MemberRepository.java에 
import java.util.List와 import org.springframework.data.domain.Sort를 추가하였다.
또한 회원 검색, 검색어가 있을 때와 없을 때를 Service에서 나눠 처리하기 위해 MemberService.java에
public List<Member> search(String keyword) { // 검색어가 없으면 전체, 있으면 아이디·이름 검색
    if (isBlank(keyword)) {
         return findAll();
    }
    String k = keyword.trim();
    return memberRepository.findByUsernameContainingOrNameContaining(k, k, Sort.by("id"));
}
를 추가하였다.
회원 검색 GET /api/admin/members?keyword=test(저는 test로 키워드가 되어 있습니다)를 받기위해 AdminApiController.java에 list()에 @RequestParam(required = false) String keyword 추가하고 search() 호출하도록 하고 오류 처리를 한곳으로 모으기 위해 create(), changeRole(), delete()에서 반복되던 try-catch 3개 제거하였다.
오류 처리를 한곳에서 처리하도록 controller 폴더에 ApiExceptionHandler.java 파일을 새로 만들고

package com.example.demo.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = AdminApiController.class) // 관리자 API 의 오류를 한 곳에서 처리
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage())); // 400 {"error": "..."}
    }
}
를 추가하여 에러 같은걸 한곳에서 처리하도록 추가하였다.

## 9주차게시판(CRUD) + 본인확인완료
글 엔티티를 만들기 위해 domain 폴더에 Post.java를 생성하여 코드를 추가하였다.
글 쓰기 준비를 위해 dto 폴더에 PostForm.java, repository 폴더에PostRepository.java 를 생성하여 추가하였다.
글 쓰기 서비스를 위해 service 폴더에PostService.java 를 생성하여 코드를 추가하였다.
게시판 컨트롤러를 활성화 하기 위해 controller 폴더에BoardController.java 를 생성하여 코드를 추가하였다.
상세 화면를 추가하기 위해 PostService.java, BoardController.java에 코드를 추가하였다.
수정, 삭제 서비스를 추가하기 위해 PostService.java에 코드를 추가하였다.
수정 · 삭제 컨트롤러를 하기 위해 BoardController.java 에 코드를 추가하였다.
만약 로그인한 사람이 글쓴이면 수정가능 다르면 403이 뜬다
관리자도 자신의 쓴 글만 수정가능 하지만 관리자는 다른사람의 글 삭제가능
본인 확인 추가를 위해 PostService.java에 콛를 수정하였다.
상세 화면을 열 때마다 viewCount 1 증가를 위해 PostService.java - findById을
public Post read(Long id) { // 상세보기: 조회수 1 증가
    Post post = findById(id);
    post.setViewCount(post.getViewCount() + 1);
    return postRepository.save(post); // id가 있으니 UPDATE
}
로 수정하였다.
그리고 나서 BoardController.java에 Post post = postService.findById(id); 부분을
Post post = postService.read(id);로 수정하였다.
내가 쓴 글 모아 보기를 구현하기 위해 PostRepository.java에 코드를 
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByAuthor_UsernameOrderByIdDesc(String username);
}
로 수정하였고 PostService.java에
public List<Post> findMine(String username) { // 내가 쓴 글(최신 글이 위로)
    return postRepository.findByAuthor_UsernameOrderByIdDesc(username);
}
를 추가하였다.BoardController.java에
@GetMapping("/my") // 내가 쓴 글: GET /board/my (로그인 필요)
public String myList(Principal principal, Model model) {
    List<Post> posts = postService.findMine(principal.getName());
    model.addAttribute("posts", posts);
    model.addAttribute("listTitle", "내가 쓴 글"); // 목록 화면 재사용, 제목만 변경
    return "board/list";
}
를 추가하여 목록 화면을 다시 쓰면서 listTitle로 제목을 내가 쓴 글로 바꾸기 위해 추가하였다.

## 10주차 페이징+ 검색+ 댓글완료
한페이지에 글 목록이 10개씩 나오도록 하기 위해 PostService.java에 코드를 추가하였다.
또한 BoardController.java 의 list()의 코드를 교체하였다.
이번엔 검색 기능을 추가할 하기 위해 PostRepository.java에 코드를 추가하였다.
또한 PostService.java 의 findPage()에 코드를 교체하였다.
그리고 BoardController.java 의 list()의 코드를 추가 교체하였다.
글의 댓글 엔티티를 추가하기 위해 domain 폴더에 Comment.java 를 생성하고 코드를 추가하였다.
댓글 리포지토리를 추가하기 위해 repository 폴더에CommentRepository.java 를 생성하고 코드를 추가하였다.
댓글 서비스를 추가하기 위해 service 폴더에 CommentService.java 를 생성하고 코드를 추가하였다.
댓글 컨트롤러를 추가하기 위해 controller 폴더에 CommentController.java 를 생성하고 코드를 추가하였다.
상세화면에 댓글 넘기기 기능을 추가하기 위해 BoardController.java에 코드를 수정하였다.
댓글 삭제 기능을 추가하기 위해 CommentService.java에 코드를 추가하였다.
그리고 관리자가 추가로 확인하거나 지울수 있도록 CommentService.java 와 CommentController.java에 코드를 추가하였다.
글 삭제 기능을 추가하기 위해 Post.java에 코드를 추가하였다.
회원 삭제 기능을 추가하기 위해 PostRepository.java 와 CommentRepository.java에 코드를 추가하였다.
또한 MemberService.java에 코드를 추가하여 서비스에서 검사하고 통과해야 회원을 삭제 할 수 있도록 하였다.
로그인한 사람이 쓴 글을 10개씩 페이지 단위로 가져오기 위해 PostRepository.java에 Page<Post> findByAuthor_Username(String username, Pageable pageable); 추가하였다.
그리고 page 번호를 받아서 10개씩, 최신 글이 위로 오게 가져오기 위해 PostService.java의 findMine 메서드 아래에 코드를
public Page<Post> findMinePage(String username, int page) { // 내가 쓴 글 10개씩
    PageRequest pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by(Sort.Direction.DESC, "id"));
    return postRepository.findByAuthor_Username(username, pageable);
}
로 추가하였다. 그리고 나서 BoardController.java의 myList 메서드를
@GetMapping("/my") // 내가 쓴 글: GET /board/my?page=0 (로그인 필요)
public String myList(@RequestParam(defaultValue = "0") int page, Principal principal, Model model) {
    Page<Post> posts = postService.findMinePage(principal.getName(), page);
    model.addAttribute("posts", posts.getContent()); // 이번 페이지 글 10개
    model.addAttribute("page", posts); // 페이지 번호 표시용
    model.addAttribute("pageUrl", "/board/my"); // 페이지 링크를 /board/my?page=1 로
    model.addAttribute("listTitle", "내가 쓴 글"); // 목록 화면 재사용, 제목만 변경
    return "board/list";
}
로 수정하였다.
작성자 이름으로 검색하기 위해 PostRepository.java의 search 메서드 아래에 코드를
@Query("SELECT p FROM Post p WHERE p.author.name LIKE %:name%")
Page<Post> searchByWriter(@Param("name") String name, Pageable pageable);
로 추가하였다.
p.author.name은 글 → 작성자 → 이름 순서로 따라가는 것이고, member 테이블 JOIN은 JPA가 자동으로 해 준다.
그리고 type에 따라 검색 방식을 고르기 위해 PostService.java의 findPage 메서드를
public Page<Post> findPage(String keyword, String type, int page) {
    PageRequest pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by(Sort.Direction.DESC, "id"));
    if (keyword == null || keyword.isBlank()) {
        return postRepository.findAll(pageable);
    }
    if ("writer".equals(type)) { // 작성자로 검색
        return postRepository.searchByWriter(keyword.trim(), pageable);
    }
    return postRepository.search(keyword.trim(), pageable); // 제목+내용 검색
}
로 수정하였다.
그리고 나서 BoardController.java의 list 메서드를
@GetMapping // 목록: GET /board?page=0&keyword=스프링&type=writer (누구나)
public String list(@RequestParam(defaultValue = "0") int page,
                   @RequestParam(required = false) String keyword,
                   @RequestParam(defaultValue = "all") String type, Model model) {
    Page<Post> posts = postService.findPage(keyword, type, page);
    model.addAttribute("posts", posts.getContent());
    model.addAttribute("page", posts);
    model.addAttribute("keyword", keyword);
    model.addAttribute("type", type); // 선택 상자 표시 + 페이지 링크에 type 유지
    return "board/list";
}
로 수정하였다

## 11주차 파일업로드+ 신청바구니+ 트랜잭션완료
모집글를 개설하기 위해 Post.java에 엔티티 코드를 추가하였다.
그전에 교수님께서 업로드 한 파일로 덮어쓰어 모집글의 틀을 변경하였다.
모집글의 폼과 서비스를 추가하기 위해 PostForm.java에 코드를 추가하였다.
이어서 PostService.java에도 코드를 추가하였다.
파일업로드 서비스를 추가하기 위해 PostForm.java와 PostService.java에 코드를 추가하였다.
파일이미지를 보여주기 위해 config 폴더에 WebConfig.java 를 생성하고 코드를 추가하였다. 그리고 SecurityConfig.java에 코드를 추가하였다.
업로드 된 사진의 크기를 설정하기 위해 application.properties에 코드를 추가하여 업로드 할 수 있는 사진의 크기를 5MB로 설정하였다.
장바구니 서비스를 추가하여기 위해 PostService.java에 코드를 추가하였다.
장바구니 컨트롤러를 추가하기 위해 controller 폴더에 CartController.java 를 생성하고 코드를 추가하였다.
또한 넣다 뺐는 기능을 추가하기 위해 CartController.java에 이어서 코드를 추가하였다.
마지막으로 세션에서 꺼내는 기능을 추가하기 위해 CartController.java에 이어서 코드를 추가하였다.
이제 장바구니에서나 또는 신청을 하기 위해 먼저 신청 엔티티를 추가할 domain 폴더에 Enrollment.java 를 생성하고 코드를 추가하였다. 그리고 신청 리포지토리를 위해 repository 폴더에 EnrollmentRepository.java 를 생성하고 코드를 추가하였다.
신청 서비스를 위해 service 폴더에EnrollmentService.java 를 생성하고 코드를 추가하고 이어서 검사기능, 저장 및 차감 기능의 대한 코드를 이어서 추가하였다.
신청 컨트롤러를 위해 CartController.java에 코드를 추가하고 신청 확정 기능을 위해 이어서 추가로 추가하였다.
바구니의 모집글을 한번에 신청하는 기능을 위해 EnrollmentService.java에 @Transactional를 추가하였다.

내 신청 내역에 취소 버튼을 만들어서, 누르면 신청 내역이 삭제되고 신청 인원이 1 줄어들게 하였다.
본인 신청만 취소할 수 있게 하고, 두 작업을 한 트랜잭션으로 묶고, save() 없이 변경 감지로 인원을 줄이기 위해 EnrollmentService.java의 맨 위 import 부분에
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.server.ResponseStatusException;
를 추가하고, confirm 메서드 아래에 코드를
@Transactional // 신청 내역 삭제 + 신청 인원 -1 을 한 트랜잭션으로
public void cancel(Long enrollmentId, String username) {
    Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "신청 내역이 없습니다."));
    if (!enrollment.getMember().getUsername().equals(username)) { // 본인 신청만 취소
        throw new AccessDeniedException("본인 신청만 취소할 수 있습니다."); // → 403
    }
    Post post = enrollment.getPost();
    post.setAppliedCount(post.getAppliedCount() - 1); // save() 없이 변경 감지로 UPDATE
    enrollmentRepository.delete(enrollment); // DELETE 신청 내역
}
로 추가하였다.
@Transactional 안에서 가져온 post는 JPA가 관리하고 있어서, save()를 부르지 않아도 메서드가 끝날 때 바뀐 값이 UPDATE된다.
중간에 오류가 나면 신청 내역 삭제와 인원 감소가 둘 다 취소(롤백)된다.
남의 신청 번호로 취소하면 AccessDeniedException이 발생해서 403이 뜬다.
그리고 나서 POST /cart/enrollments/{id}/cancel 주소를 만들기 위해 CartController.java의 confirm 메서드 아래에 코드를
@PostMapping("/enrollments/{id}/cancel") // 신청 취소: POST /cart/enrollments/3/cancel
public String cancel(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
    enrollmentService.cancel(id, principal.getName());
    redirect.addFlashAttribute("message", "신청이 취소되었습니다.");
    return "redirect:/cart";
}
로 추가하였다.
마지막으로 취소 버튼이 보이도록 cart.html의 연습 ① 부분에서 주석 표시(<!--/* 와 */-->)를 지웠다.
마감된 모집글도 취소하면 appliedCount가 줄어서 isFull()이 false가 되므로 다시 모집 중으로 바뀐다.

신청자가 있는 모집글이나 신청 내역이 있는 회원을 삭제하면 외래 키 때문에 500 오류가 나서, 삭제를 막고 안내 메시지가 나오게 하였다.
글과 댓글은 함께 삭제(cascade)했지만, 모집글과 신청 내역은 신청한 사람이 모르게 사라지면 안 되고, 회원과 신청 내역은 신청 인원 계산이 어긋나기 때문에 막기로 하였다.
신청자와 신청 내역이 있는지 확인하기 위해 EnrollmentRepository.java의 findByMember_UsernameOrderByIdDesc 아래에 코드를
boolean existsByPost(Post post);       // 이 모집글에 신청자가 있는지
boolean existsByMember(Member member); // 이 회원의 신청 내역이 있는지
로 추가하였다.
그리고 신청자가 있는 모집글 삭제를 막고, 글을 지울 때 포스터 파일도 지우기 위해 PostService.java의 맨 위에
import com.example.demo.model.repository.EnrollmentRepository;
를 추가하고, private FileStore fileStore; 아래에
@Autowired // 신청자 확인용
private EnrollmentRepository enrollmentRepository;
를 추가하였다.
그리고 delete 메서드를
public void delete(Long id) { // 글삭제(본인또는관리자)
    Post post = findById(id);
    if (!isAdmin())
        checkWriter(post); // 관리자는 누구 글이든 삭제가능
    if (enrollmentRepository.existsByPost(post)) { // 신청자가 있으면 삭제 막기
        throw new IllegalStateException("신청자가 있는 모집글은 삭제할 수 없습니다.");
    }
    postRepository.delete(post);
    fileStore.delete(post.getPosterFile()); // 포스터 파일도 삭제
}
로 수정하였다.
포스터가 없는 글은 posterFile이 null이라 fileStore.delete가 그냥 넘어간다.
그리고 나서 신청자가 있으면 상세 화면에 안내 메시지가 나오게 하기 위해 BoardController.java의 delete 메서드를
@PostMapping("/{id}/delete") // 삭제처리: POST /board/3/delete
public String delete(@PathVariable Long id) {
    try {
        postService.delete(id);
        return "redirect:/board?deleted"; // 목록+ "삭제되었습니다"
    } catch (IllegalStateException e) { // 신청자가 있는 모집글
        return "redirect:/board/" + id + "?deleteError"; // 상세 화면 + 안내 메시지
    }
}
로 수정하였다.
?deleteError로 돌아가면 detail.html에 이미 있는 "신청자가 있는 모집글은 삭제할 수 없습니다." 문구가 보인다.
마지막으로 신청 내역이 있는 회원 삭제를 막기 위해 MemberService.java의 맨 위에
import com.example.demo.model.repository.EnrollmentRepository;
를 추가하고, private CommentRepository commentRepository; 아래에
@Autowired // 신청 내역 확인용
private EnrollmentRepository enrollmentRepository;
를 추가하였다.
그리고 deleteMember 메서드에서 글·댓글을 검사하는 if 블록 아래, memberRepository.delete(member); 바로 위에 코드를
if (enrollmentRepository.existsByMember(member)) { // 신청 내역이 있으면 삭제 막기
    throw new IllegalArgumentException("신청 내역이 있는 회원은 삭제할 수 없습니다.");
}
로 추가하였다.
IllegalArgumentException은 기존 ApiExceptionHandler가 400으로 바꿔 주기 때문에 API로 삭제하면 400과 안내 메시지가 나온다.

## 12주차WebSocket 실시간 알림 완료
WebSocket을 켜기 위해 pom.xml에 시큐리티 의존성 아래에 추가했다.
그리고 SecurityConfig.java에 코드를 추가하였다.
남은 자리 메시지를 추가하기 위해 dto 폴더에SeatMessage.java 를 생성하고 코드를 추가하였다.
또한 EnrollmentService.java에 코드를 추가하였다.
커밋 뒤에 보내기 이벤트를 추가하기 위해 service 폴더에 RealtimeNotifier.java를 생성하고 코드를 추가하였다. 그런다음 EnrollmentService.java에 코드를 추가하였다.
개인 알림 메시지를 추가하기 위해 dto 폴더에 Notification.java 를 생성하고 코드를 추가하였다.
그런다음 RealtimeNotifier.java에 코드를 추가하였다. 그리고 이벤트를 발생시키기 위해 EnrollmentService.java에 코드를 추가하였다.

신청 취소에 실시간 기능을 추가해서, 취소하면 열어 둔 화면의 남은 자리가 바로 다시 늘어나고 모집글 쓴 사람에게 "OO님이 '...' 신청을 취소했습니다." 알림이 가게 하였다.
cancel()에는 이미 @Transactional이 붙어 있어서 이벤트만 던지면 되기 때문에 EnrollmentService.java의 cancel 메서드에서 enrollmentRepository.delete(enrollment); 아래에 코드를
eventPublisher.publishEvent(SeatMessage.from(post)); // 남은 자리 다시 늘어난 것을 모두에게
eventPublisher.publishEvent(new Notification(post.getAuthor().getUsername(), // 모집글 쓴 사람에게 취소 알림
        enrollment.getMember().getName() + "님이 '" + post.getTitle() + "' 신청을 취소했습니다.", post.getId()));
로 추가하였다.
SeatMessage는 /topic/seats를 구독한 모든 화면에 가서 마감이었던 글도 모집 중으로 바뀌고 남은 자리가 늘어난다.
Notification은 모집글 쓴 사람에게만 /user/queue/notifications로 간다.
두 이벤트 모두 RealtimeNotifier의 @TransactionalEventListener가 커밋이 성공한 뒤에 보내기 때문에, 취소가 롤백되면 메시지도 가지 않는다
내 글에 다른 사람이 댓글을 달면 글쓴이에게 "OO님이 '...' 에 댓글을 남겼습니다." 알림이 가게 하였고, 내 글에 내가 댓글을 달면 알림이 가지 않게 하였다.
이벤트를 던지기 위해 CommentService.java의 맨 위에
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.model.dto.Notification;
를 추가하고, private PostService postService; 아래에
@Autowired // 이벤트 발행
private ApplicationEventPublisher eventPublisher;
를 추가하였다.
그리고 write 메서드 위에 @Transactional을 붙이고, 마지막 return commentRepository.save(comment); 부분을
Comment saved = commentRepository.save(comment); // INSERT
String writer = post.getAuthor().getUsername();
if (!writer.equals(username)) { // 내 글에 내 댓글은 알림 없음
    eventPublisher.publishEvent(new Notification(writer,
            author.getName() + "님이 '" + post.getTitle() + "' 에 댓글을 남겼습니다.", post.getId()));
}
return saved;
로 수정하였다.
10주차 CommentService.write()에는 @Transactional이 없었는데, @TransactionalEventListener는 트랜잭션이 커밋된 뒤에 실행되기 때문에 트랜잭션이 없으면 이벤트를 던져도 알림이 오지 않는다.

## 13주차동시성제어+ 선착순신청완료
신청 api를 추가하기 위해 controller 폴더에 EnrollmentApiController.java 를 생성하고 코드를 추가하였다. 그리고 서버 검사를 위해 EnrollmentService.java confirm() 에 코드를 추가하였다.
또한 ApiExceptionHandler.java 코드를 추가하였다.
비관적 - 잠그고 읽기 부분을 추가하기 위해 PostRepository.java에 코드를 추가하였다. 그리고 EnrollmentService.java confirm()에 코드를 수정하였다.
중복막기 - UNIQUE 제약을 추가하기 위해 Enrollment.java : @Table의 코드를 수정하였다. 또한 EnrollmentService.java에 코드를 수정하였다.
모집글 F, G를 함께 신청할 때 짝수 번째 회원은 G, F 순서로 신청하게 실험하면, 정원 30으로 넉넉한데도 30명 중 10명 안팎이 500 오류가 났다.
confirm()에서 findByIdForUpdate로 모집글을 잠그면서 읽는데, A는 F를 잠그고 G를 기다리고 B는 G를 잠그고 F를 기다리면서 서로의 열쇠를 기다리는 교착 상태(데드락)가 생겼기 때문이다.
모두 같은 순서로 잠그면 교착이 없기 때문에 EnrollmentService.java의
를 추가하고, confirm 메서드의 for문을
for (Long postId : postIds)에서
for (Long postId : new TreeSet<>(postIds))  // 번호 순서로 정렬해서 모두 같은 순서로 잠근다 
로 수정하였다.
TreeSet은 들어온 순서와 상관없이 번호 순으로 정렬해 주기 때문에 G, F로 들어와도 F, G 순서로 처리된다.
고치기 전에는 성공 20, 서버 오류 10이었고, 고친 뒤에는 30명 모두 성공하고 서버 오류는 0이 되었다.
CartController와 EnrollmentApiController가 모두 같은 confirm()을 사용하기 때문에 이 한 곳만 고치면 화면과 API 모두 적용된다.

## 15주차 기말고사 정리 (9~13주차)

> 범위: 함수 및 내부 파라미터 의미 / 이론 용어 및 내부 동작과정

### 1. 함수 · 어노테이션과 파라미터 의미

| 이름 | 파라미터 / 의미 |
|---|---|
| `@ManyToOne(fetch = LAZY)` + `@JoinColumn(name = "member_id")` | N:1 연결 / 지연 로딩(쓸 때 조회) / 외래 키(FK) 컬럼 이름 |
| `PageRequest.of(page, size, sort)` | 페이지 번호(**0부터**) / 한 페이지 개수 / 정렬(`Sort.by(DESC, "id")`) |
| `Page` : `getContent` `getTotalPages` `getTotalElements` `isFirst` `isLast` | 현재 목록 / 전체 페이지 수 / 전체 글 수 / 첫·마지막 페이지 여부 |
| `@Query` + `@Param("keyword")` + `Pageable`(맨 뒤) | JPQL(엔티티·필드 이름 사용) / `:keyword`와 이름 일치 / ORDER BY·LIMIT·count 자동 |
| `@RequestParam(defaultValue, required=false)` | 값이 없을 때 기본값 / 없어도 되는 값(null) |
| `cascade = REMOVE`, `mappedBy`, `@ToString.Exclude` | 부모 삭제 시 자식도 삭제 / FK 주인 지정(읽기 전용 쪽) / 양방향 무한 반복 방지 |
| `existsBy…` / `countBy…` / `findBy…` | 있나(limit 1, boolean) / 개수 / 목록 |
| `MultipartFile` : `isEmpty` `getOriginalFilename` `getContentType` `getSize` | 파일 선택 여부 / 원본 이름(믿으면 안 됨) / 브라우저가 붙인 종류(조작 가능) / 크기 |
| `max-file-size`, `max-request-size` | 파일 1개 최대(기본 1MB) / 요청 전체 최대(기본 10MB), 초과 시 **413** |
| `HttpSession.getAttribute / setAttribute` | 세션 보관함에서 꺼내기 / 넣기 (바구니는 모집글 **번호만**, `LinkedHashSet`) |
| `@Transactional`, `rollbackFor` | 여러 작업을 한 묶음(커밋/롤백) / 체크 예외도 롤백하도록 지정 |
| `addEndpoint("/ws")` · `enableSimpleBroker("/topic","/queue")` · `setApplicationDestinationPrefixes("/app")` · `setUserDestinationPrefix("/user")` | 연결 주소 / 서버→브라우저 주소 / 브라우저→서버 주소 / 개인 전송 접두사 |
| `SimpMessagingTemplate.convertAndSend(주소, 객체)` | 그 주소를 구독한 **모든 사람**에게 (객체 → JSON) |
| `convertAndSendToUser(아이디, 주소, 메시지)` | 그 로그인 아이디의 **한 사람**에게 (`/user/queue/…` 구독) |
| `ApplicationEventPublisher.publishEvent(객체)` | 이벤트 던지기 (트랜잭션 안) |
| `@TransactionalEventListener(phase)` | 커밋 뒤 실행. 기본 `AFTER_COMMIT` (그 외 `AFTER_ROLLBACK`, `AFTER_COMPLETION`, `BEFORE_COMMIT`) |
| `@Lock(PESSIMISTIC_WRITE)` | `SELECT … FOR UPDATE` : 읽을 때 행을 잠금 |
| `@Version` | 낙관적 잠금: 저장 시 버전 비교 |
| `@UniqueConstraint(columnNames = {"member_id","post_id"})` | 같은 조합은 DB가 한 줄만 허용 / 위반 시 `DataIntegrityViolationException` |
| `@ExceptionHandler(IllegalStateException.class)` | 정원 마감·중복 신청을 **409 Conflict**로 응답 |

### 2. 이론 용어

- **CRUD** : Create/Read/Update/Delete ↔ INSERT/SELECT/UPDATE/DELETE ↔ `save`/`findById`/`save`/`delete`. HTML 폼은 GET·POST만 가능하여 `/edit`, `/delete`를 주소 끝에 붙임.
- **본인 확인** : 인증(로그인) → 인가(역할) → **주인 확인**(서비스 코드의 `checkWriter`). 남의 글 **403**, 없는 글 **404**. 화면 버튼 숨김만으로는 부족하므로 서버가 반드시 확인.
- **변경 감지(Dirty Checking)** : 트랜잭션 안에서 조회한 엔티티 값만 바꿔도 커밋 때 UPDATE 자동 실행. `save()`는 id가 없으면 INSERT, 있으면 UPDATE.
- **FK / 참조 무결성** : 가리키는 데이터가 있으면 DB가 삭제를 거부. 삭제 방법 3가지 = 막기 / 함께 삭제(cascade) / 삭제 표시.
- **LAZY vs EAGER** : LAZY는 쓸 때 조회(프록시), `@ManyToOne` 기본은 EAGER라 직접 LAZY로 지정. **N+1 문제**는 목록 1번 + 글마다 연관 조회 N번 → fetch join, `@BatchSize`로 해결.
- **Page vs Slice** : Page는 count SQL 포함(전체 페이지 수 알 수 있음), Slice는 count 없음(더보기·무한 스크롤). OFFSET은 뒤 페이지일수록 느림 → 키셋 페이징.
- **SQL 인젝션과 파라미터 바인딩** : 문자열을 이어 붙이면 입력이 SQL로 실행됨. `:param` 바인딩은 값이 항상 데이터로만 전달됨.
- **PRG 패턴** : POST → Redirect → GET. 새로고침 시 중복 제출 방지 (redirect 시 model은 사라지므로 주소 파라미터·flash 사용).
- **업로드 보안 4원칙** : ① 확장자 허용 목록 ② 파일 내용 확인 ③ 저장 이름은 서버가 UUID로 ④ 웹 폴더와 분리된 `uploads/`. 폼에 `enctype="multipart/form-data"` 필요.
- **트랜잭션 / ACID** : 원자성·일관성·격리성·지속성. 커밋 = 모두 확정, 롤백 = 모두 취소. RuntimeException만 기본 롤백.
- **@Transactional 함정 4가지** : 체크 예외는 커밋됨 / 예외를 try-catch로 삼키면 커밋됨 / 같은 클래스 안 `this` 호출은 프록시를 안 거쳐 무효 / 파일·메시지는 롤백되지 않음.
- **WebSocket / STOMP** : HTTP로 `Upgrade: websocket` 요청 → 서버 **101 Switching Protocols** → 연결 유지, 서버가 먼저 전송 가능 (`ws://`, `wss://`). STOMP는 그 위의 구독·발행 약속이고 **브로커**가 구독자에게 분배. Origin 검사 때문에 `setAllowedOrigins("*")`는 금지.
- **폴링 / 롱 폴링 / SSE / WebSocket** : 주기적 질문 / 변화 때까지 응답 지연 / 서버→브라우저 단방향 / 양방향 연결.
- **/topic vs /user/queue vs /app** : 구독자 전체 / 특정 사용자 / 브라우저→서버(`@MessageMapping`).
- **유령 메시지** : 롤백됐는데 이미 보낸 실시간 메시지는 되돌릴 수 없어 화면과 DB가 어긋남 → 이벤트로 던지고 `AFTER_COMMIT`에서 전송. 트랜잭션이 없으면 리스너는 실행되지 않음.
- **경쟁 상태 / 갱신 분실 / 교착(Deadlock)** : 읽기→검사→저장 사이의 틈에 다른 요청이 끼어듦 / 둘 다 옛 값으로 고쳐 한 번이 사라짐 / 서로의 잠금을 기다리다 멈춤(MySQL이 하나를 롤백 → 500).
- **낙관적 vs 비관적 잠금** : 저장할 때 버전 비교(실패 후 재시도, 충돌이 드문 곳) vs 읽을 때 `FOR UPDATE`(기다림, 선착순). 스냅숏 읽기(REPEATABLE READ)의 일반 SELECT는 옛 사진, 잠금 읽기는 최신 값.
- **UNIQUE 제약** : 코드 검사(`existsBy…`)는 친절한 안내, UNIQUE는 마지막 방어선. `synchronized`는 서버 한 대용이라 서버 여러 대에서는 무효(분산 잠금·대기열 필요).

### 3. 내부 동작 과정

**페이징 목록**
`/board?page=1&keyword=…` → `PageRequest.of(1, 10, id DESC)` → SQL 2번(`LIMIT 10 OFFSET 10` + `count`) → `Page` → 화면에 `getContent()`와 페이지 번호 표시 (keyword를 페이지 링크에 유지).

**글 수정·삭제**
요청 → `findById`(없으면 404) → `checkWriter`(로그인 아이디 ≠ 글쓴이면 403, 삭제는 관리자 허용) → 값 변경·`save` → UPDATE/DELETE → redirect.

**파일 업로드**
`multipart/form-data` → `MultipartFile` → 확장자 허용 검사 → 앞 바이트로 이미지 확인 → `UUID.확장자`로 `uploads/`에 저장 → DB에는 파일 이름만 저장 → `/uploads/**` 리소스 핸들러로 노출. 크기 초과는 413.

**신청 확정 (`@Transactional confirm`)**
(13주차) 모집글을 `FOR UPDATE`로 잠금 조회 → 이미 신청했는지·마감인지 검사 → 신청 내역 INSERT(UNIQUE 위반 시 예외로 변환) → 신청 인원 +1 UPDATE → 이벤트 `publishEvent` → **커밋** → `AFTER_COMMIT` 리스너가 `/topic/seats`(전체)와 `/user/queue/notifications`(글쓴이)로 전송. 중간에 예외가 나면 **롤백**되고 메시지도 가지 않음. API는 예외를 409로 응답.

**WebSocket 연결**
브라우저 `Upgrade: websocket` + `Sec-WebSocket-Protocol: v12.stomp` + `Origin` → 서버 101 → STOMP `CONNECT` → `CONNECTED` → `SUBSCRIBE /topic/seats`, `/user/queue/notifications` → 서버가 `convertAndSend`/`convertAndSendToUser`로 푸시.

**동시 신청 처리 비교 (정원 5, 30명 동시)**
잠금 없음 = 정원 초과·숫자 불일치·교착 500 / 낙관적 = 정원은 지키나 다수 실패 / **비관적 = 성공 5, 거절 25, 오류 0**.

### 4. 상태 코드 한눈에

`101` WebSocket 전환 · `401` 로그인 필요 · `403` 권한 없음(남의 글) · `404` 없는 글 · `409` 정원 마감·중복(충돌) · `413` 파일 너무 큼 · `500` 처리 안 된 서버 오류(교착, 외래 키 위반 등)
