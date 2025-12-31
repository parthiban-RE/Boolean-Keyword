package com.booleankey.controller;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.web.bind.annotation.PathVariable;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.compress.utils.IOUtils;
import org.apache.tika.Tika;
import org.apache.tika.parser.ParseContext;
import org.hibernate.boot.Metadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.util.StringUtils;
import com.booleankey.model.Dataowner;
import com.booleankey.model.Dataupload;
import com.booleankey.model.Searchfile;
import com.booleankey.model.User;
import com.booleankey.repository.DataownerRepository;
import com.booleankey.repository.DatauploadRepository;
import com.booleankey.repository.UserRepository;
import com.booleankey.service.KeywordExtractor;
import com.booleankey.service.SearchableEncryption;
import com.booleankey.service.UserService;
import com.booleankey.repository.SearchRepository;
import antlr.Parser;



@Controller
@CrossOrigin(origins = "*")
public class MainController {

	
	
	@Autowired
	private UserService userServe;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private DataownerRepository dataRepo;
			
	@Autowired
	private DatauploadRepository uploadRepo;
	
	
	@Autowired
	private KeywordExtractor keyword;
	
	@Autowired
	private SearchableEncryption search;
	
	@Autowired
	private SearchRepository searchRepo;
	
	private SecretKey secretKey;
	
	@Value("${BASE_DIRECTORY_PATH}")
    private String baseDirectoryPath;
	    
	 
	
	
	@GetMapping("/")
	public String viewHomePage() {

		return "/index";
	}

	
	@GetMapping("/userindex")
	public String userin() {
		return "/userindex";
	}
	
	
	@GetMapping("/ownerindex")
	public String clientinde() {

		return "/ownerindex";
	}
	
	
		
	@GetMapping("/signup")
	public String viewSignupPage() {
		return "signup";
	}
	
	@GetMapping("/user/login")
	public String viewLoginPage() {
		return "login";
	}
	
	@RequestMapping("/login")
	public String login() {
		return "login";

	}
	
	
	
	@RequestMapping(value = "/signup", method = RequestMethod.POST)
	public String signuppost(HttpServletRequest request, User data)throws NoSuchAlgorithmException {

		userServe.userregistration(data);
		
		System.out.println("User Email" + data.getEmail());  
		data.setPassword(passwordEncoder.encode(data.getPassword()));
		
		//String key[]= userServe.generateKeys();
		//System.out.println("privatekey"+key);
		//String datas="Your PublicKey And PrivateKey";
		//data.setPublickey(key[1]);
		//data.setPrivatekey(key[0]);
		//userServe.sendSimpleEmail(data.getEmail(), "Your Subject: "+datas, "User Public Key: " + data.getPublickey() + "\n User Private Key: " + data.getPrivatekey());
		userRepo.save(data);
		return "redirect:/login";
		
	}



	@RequestMapping("/ownersignup")
	public String client() {
		return "ownersignup";
	}
	

	
	@RequestMapping(value = "ownersignup", method = RequestMethod.POST)
	public String client(HttpServletRequest request ,Dataowner data)throws NoSuchAlgorithmException {

		userServe.dataownerregistration(data);
		System.out.println("owner Email" + data.getEmail());  
		data.setPassword(passwordEncoder.encode(data.getPassword()));	
		
		//String key[]= userServe.generateKeys();
		//System.out.println("keys......."+key);
		//cli.setPublickey(key[1]);
		//cli.setPrivatekey(key[0]);
		//cli.getUsername();
		//userServe.sendSimpleEmail(cli.getEmail(), "User Name: "+cli.getUsername(), "Client Public Key: " + cli.getPublickey() + "\n Client Private Key: " + cli.getPrivatekey());
		dataRepo.save(data);
		return "redirect:/ownerlogin";
		
	}
	
	@GetMapping("/ownerlogin")
	public String clientlogin() {
		return "ownerlogin";
	}
	
	@RequestMapping("/ownerlogin")
	public String cllogin() {
		return "ownerlogin";

	}	
	
	
	
	@GetMapping("/dataowner/upload")
	public String upload() {
		return "uploaddoc";
	}
	@GetMapping("/up")
	public String up() {
		return "upload";
	}
	
	public MainController(DatauploadRepository uploadRepo, KeywordExtractor keywordExtractor, SearchableEncryption searchableEncryption) throws NoSuchAlgorithmException {
        this.uploadRepo = uploadRepo;
        this.keyword = keywordExtractor;
        this.search = searchableEncryption;
        this.secretKey = searchableEncryption.generateKey(); // generate a secret key at startup
    }
	
	
	
	@PostMapping("/dataowner/uploadfile")
	public String uploadFile(@RequestParam("file") MultipartFile file, Model model,Principal principal) throws Exception {
	    if (file.isEmpty()) {
	        model.addAttribute("error", "Please select a file to upload.");
	        return "error";
	    }

	    try {
	        
	        byte[] fileBytes = file.getBytes();	        	  
	        byte[] encryptedFileContent = search.encryptFileContent(fileBytes, secretKey);
	        String encryptedContentBase64 = Base64.getEncoder().encodeToString(encryptedFileContent);
	        System.out.println("encryptedContentBase64......" + encryptedContentBase64);
	        
	        
	        List<String> keywords = keyword.extractKeywords(new ByteArrayInputStream(fileBytes));
	        System.out.println("keywords........"+keywords);
	        
	        
	        String searchableIndex = search.generateSearchableIndex(keywords, secretKey);
	        System.out.println("searchableIndex........"+searchableIndex);
	        
	        
	        Dataupload upload = new Dataupload();
	        upload.setFileName(file.getOriginalFilename());
	        upload.setSearchableIndex(searchableIndex);
	        upload.setSecretkey(Base64.getEncoder().encodeToString(secretKey.getEncoded()));
	        upload.setKeywords(String.join(", ", keywords));
	        upload.setContent(encryptedContentBase64);

	        StringBuilder keywordHashes = new StringBuilder();
	        for (String keyword : keywords) {
	            String keywordHash = generateHash(keyword);
	            System.out.println("Hash for keyword '" + keyword + "': " + keywordHash);
	            keywordHashes.append(keywordHash).append(", "); 
	        }	
	        
	        Dataowner owner = dataRepo.findByEmail(principal.getName());
			System.out.println("ownername......" + owner.getName());
			owner = dataRepo.findById(dataRepo.findByName(owner.getName()).getId());
			owner.getId();
			upload.setOwner(owner);

			 Path filePath = Paths.get(baseDirectoryPath, file.getOriginalFilename());
		     Files.write(filePath, fileBytes);
			
	        String keywordHashesStr = keywordHashes.substring(0, keywordHashes.length() - 2);
	        upload.setKeywordhash(keywordHashesStr);
            System.out.println("keywordhashstr:"+keywordHashesStr);
	        uploadRepo.save(upload);
	        
	        model.addAttribute("message", "File uploaded and encrypted successfully.");
	        return "redirect:/dataowner/upload";
	    } catch (IOException e) {
	        model.addAttribute("error", "File upload failed:" + e.getMessage());
	        return "error";
	    }
	}
	
	
	
	@GetMapping("/user/searching")
	public String upert() {
		return "search";
	}
	
	
	@GetMapping("/search")
	public String searchFiles(@RequestParam("query") String query, Model model) {
	    List<Dataupload> uploads = uploadRepo.findAll();
	    if (uploads == null || uploads.isEmpty()) {
	        model.addAttribute("message", "No files available to search.");
	        return "searchresult";
	    }

	    // Tokenize the query based on boolean operators
	    List<String> tokens = tokenizeQuery(query);
	    List<Dataupload> matchingUploads = new ArrayList<>();

	    for (Dataupload upload : uploads) {
	        String keywordHashesStr = upload.getKeywordhash();
	        if (keywordHashesStr == null || keywordHashesStr.trim().isEmpty()) {
	            System.err.println("Keyword hash is null or empty for file:" + upload.getFileName());
	            continue;
	        }

	        List<String> keywordHashes = Arrays.asList(keywordHashesStr.split(", "));

	        boolean matches = evaluateBooleanQuery(tokens, keywordHashes);
	        System.out.println("tokens " + tokens);
	        System.out.println("keywordHashes " + keywordHashes);
	        if (matches) {
	            matchingUploads.add(upload);
	            System.out.println("Matching upload: " + upload.getFileName());
	        }
	    }

	    if (!matchingUploads.isEmpty()) {
	        model.addAttribute("results", matchingUploads);
	    } else {
	        model.addAttribute("message", "No files matched the search query.");
	    }

	    return "searchresult";
	}
	
	// Method to tokenize the query
	private List<String> tokenizeQuery(String query) {
	    
	    return Arrays.asList(query.split("\\s+"));
	}
	 
	 
	
   
   

        //HASH GENERATION//

	public String generateHash(String input) {
	    try {
	        MessageDigest digest = MessageDigest.getInstance("MD5");
	        byte[] encodedhash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
	        return bytesToHex(encodedhash);
	    } catch (NoSuchAlgorithmException e) {
	        throw new RuntimeException(e);
	    }
	}

	private String bytesToHex(byte[] hash) {
	    StringBuilder hexString = new StringBuilder();
	    for (byte b : hash) {
	        String hex = Integer.toHexString(0xff & b);
	        if (hex.length() == 1) {
	            hexString.append('0');
	        }
	        hexString.append(hex);
	    }
	    return hexString.toString();
	}
	
	            //BOOLEAN KEYWORD SEARCH//   
	
	private boolean evaluateBooleanQuery(List<String> tokens, List<String> keywordHashes) {
	    boolean result = false;
	    boolean currentResult = false;
	    String operator = "OR"; // Default operator is OR

	    for (String token : tokens) {
	        if (token.equalsIgnoreCase("AND") || token.equalsIgnoreCase("OR") || token.equalsIgnoreCase("NOT")) {
	            operator = token.toUpperCase();
	        } else {
	            String queryHash = generateHash(token);
	            System.out.println("Query hash for '" + token + "': " + queryHash);
	            switch (operator) {
	                case "AND":
	                    currentResult = keywordHashes.contains(queryHash);
	                    result = result && currentResult;
	                    break;
	                case "OR":
	                    currentResult = keywordHashes.contains(queryHash);
	                    result = result || currentResult;
	                    break;
	                case "NOT":
	                    currentResult = !keywordHashes.contains(queryHash);
	                    result = result && currentResult;
	                    break;
	                default:
	                    currentResult = keywordHashes.contains(queryHash);
	                    result = currentResult;
	                    break;
	            }
	        }
	    }

	    return result;
	}

	
	@PostMapping("/user/savefile")
    public String saveFile(@RequestParam("fileId") Long fileId, Model model,Principal principal) {
        try {
        	
        	User user = userRepo.findByEmail(principal.getName());
 			System.out.println("username......" + user.getUsername());
 			user = userRepo.findById(userRepo.findByUsername(user.getUsername()).getId());
 			user.getId();
            
            Dataupload upload = uploadRepo.findById(fileId)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid file ID: " + fileId));

           
            Searchfile search = new Searchfile();
            search.setFilename(upload.getFileName());
            search.setContent(upload.getContent());
            search.setSecretkey(upload.getSecretkey());
            search.setUser(user);
            search.setUpload(upload);
            search.setOwnerid(upload.getOwner().getId());
            //search.setUserstatus("Accepted");
            searchRepo.save(search);
            System.out.println("seckey......."+upload.getSecretkey());

      model.addAttribute("message", "File saved successfully.");
        } catch (Exception e) {
            model.addAttribute("error", "Error saving file: " + e.getMessage());
            model.addAttribute("search", search);
        }
        return "searchresult"; 
    }

	
	@GetMapping("/dataowner/allsearchfiles")
    public String getAllSearchFiles(Model model, Principal principal) {
        
		    Dataowner currentUser = dataRepo.findByEmail(principal.getName());
			System.out.println("username......" + currentUser.getName());
			currentUser = dataRepo.findById(dataRepo.findByName(currentUser.getName()).getId());
			currentUser.getId();

        List<Searchfile> searchFiles = searchRepo.findByOwnerid(currentUser.getId());
        System.out.println("ownername"+currentUser.getId());
        model.addAttribute("searchFiles", searchFiles);
        return "allsearchfiles"; 
    }
	
	
	

	    @RequestMapping(value = "/dataowner/accept", method = RequestMethod.POST, params = "accept")
	    public String accept(@RequestParam("id") long id, HttpServletRequest request, Model model, Principal principal) {
	        try {
	            System.out.println("inside accept..........");
	            Searchfile sear = searchRepo.findByid(id);
	            System.out.println("id........." + sear.getId());

	            // Update the status to Accepted
	            sear.setStatus("Accepted");
	            searchRepo.save(sear);
	            return "allsearchfiles"; // Return the appropriate view name
	        } catch (Exception e) {
	            model.addAttribute("error", "Error accepting file: " + e.getMessage());
	            return "error"; // Return the error view
	        }
	    }
	    
	    
	    @RequestMapping(value = "/user/userfiles", method = RequestMethod.GET)
	    public String getall(Model model, Principal principal) {
	    	User user = userRepo.findByEmail(principal.getName());
			System.out.println("username......" + user.getUsername());
			user = userRepo.findById(userRepo.findByUsername(user.getUsername()).getId());
			user.getId();

	        List<Searchfile> searchFiles = searchRepo.findByUser_id(userRepo.findByUsername(user.getUsername()).getId());
	        searchFiles = searchRepo.findByStatus("Accepted");
	        for (Searchfile Files : searchFiles) {

	        	System.out.println("status....." + Files.getStatus());
	        	System.out.println("USER ID....." + Files.getUser().getId());
	        }
	        
	        model.addAttribute("searchFiles", searchFiles);
	        
	        return "userfiles"; 
	    }
	    
	    
	        //decrypt//
	    
	    public byte[] decryptFileContent(byte[] content, SecretKey secretKey) throws Exception {
	        Cipher cipher = Cipher.getInstance("AES"); 
	        cipher.init(Cipher.DECRYPT_MODE, secretKey);
	        return cipher.doFinal(content);
	    }
	    
	    @RequestMapping(value = "/user/decrypt", method = RequestMethod.POST, params = "accept")
	    public String useraccept(@RequestParam("id") long id, HttpServletRequest request, Model model, Principal principal) {
	        try {
	            System.out.println("inside accept..........");
	            Searchfile sear = searchRepo.findByid(id);
	            System.out.println("id........." + sear.getId());

	            
                 String content =sear.getContent();
                 String secretKeyStr = sear.getSecretkey();
                 
	            
	            byte[] contentBytes = Base64.getDecoder().decode(content);
	            byte[] secretKeyBytes = Base64.getDecoder().decode(secretKeyStr);

	            SecretKey secretKey = new SecretKeySpec(secretKeyBytes, "AES");

	            // Decrypt the content
	            byte[] decryptedBytes = decryptFileContent(contentBytes, secretKey);
	            
	            request.getSession().setAttribute("decryptedBlob", decryptedBytes);
	            model.addAttribute("fileId", sear.getId());
	            
	            String decryptedContent = new String(decryptedBytes);
                System.out.println("decryptedBytes"+decryptedBytes);
	            model.addAttribute("decryptedContent", decryptedContent);
	            System.out.println("decryptedContent"+decryptedContent);
	            sear.setContent(decryptedContent);
	            searchRepo.save(sear);
	            return "userfiles"; 

	        } catch (Exception e) {
	            model.addAttribute("error", "Error accepting file: " + e.getMessage());
	            return "error"; 

	        }
	    }
	    
	    
	    private static final String UPLOAD_DIR = "uploads";
	    @GetMapping("/user/download/{id}")
	    public ResponseEntity<Resource> downloadFile(@PathVariable long id) {
	        try {
	        	System.out.println("file.....");
	            Searchfile sear = searchRepo.findByid(id);
	            String decryptedFileName = sear.getFilename();
	            System.out.println("decryptedFileName....."+decryptedFileName);
	            Path filePath = Paths.get(UPLOAD_DIR).resolve(decryptedFileName).normalize();
	            System.out.println("filePath....."+filePath);
	            Resource resource = new UrlResource(filePath.toUri());
	            System.out.println("resource....."+resource);

	            if (resource.exists()) {
	                return ResponseEntity.ok()
	                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
	                        .body(resource);
	                
	            } else {
	                return ResponseEntity.notFound().build();
	            }
	        } catch (Exception e) {
	            return ResponseEntity.internalServerError().build();
	        }
	    }
	      
}




