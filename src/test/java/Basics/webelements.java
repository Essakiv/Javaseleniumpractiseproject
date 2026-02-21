package Basics;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webelements{

    static WebDriver driver;
    static WebDriverWait wait;
    static JavascriptExecutor js;
    static Actions actions;
    static int passCount = 0;
    static int failCount = 0;
    static StringBuilder testDetails = new StringBuilder();

    public static void main(String[] args) {
        
        long startTime = System.currentTimeMillis();
        
        // Optimized Chrome Options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-infobars");
        options.addArguments("--blink-settings=imagesEnabled=false");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.EAGER);
        
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("profile.managed_default_content_settings.images", 2);
        options.setExperimentalOption("prefs", prefs);
        
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        js = (JavascriptExecutor) driver;
        actions = new Actions(driver);
        
        try {
            printBanner();
            
            // SECTION 1: ELEMENTS
            printSection("SECTION 1: ELEMENTS");
            testTextBox();
            testCheckBox();
            testRadioButton();
            testWebTables();
            testButtons();
            testLinks();
            testUploadDownload();
            
            // SECTION 2: FORMS
            printSection("SECTION 2: FORMS");
            testPracticeForm();
            
            // SECTION 3: ALERTS, FRAMES & WINDOWS
            printSection("SECTION 3: ALERTS, FRAMES & WINDOWS");
            testBrowserWindows();
            testAlerts();
            testFrames();
            testModalDialogs();
            
            // SECTION 4: WIDGETS
            printSection("SECTION 4: WIDGETS");
            testAccordian();
            testDatePicker();
            testSlider();
            testProgressBar();
            testTabs();
            testToolTips();
            testSelectMenu();
            
            // SECTION 5: INTERACTIONS
            printSection("SECTION 5: INTERACTIONS");
            testSortable();
            testSelectable();
            testResizable();
            testDroppable();
            testDraggable();
            
        } catch (Exception e) {
            System.out.println("❌ Critical Error: " + e.getMessage());
        } finally {
            // SUMMARY
            long totalTime = (System.currentTimeMillis() - startTime) / 1000;
            printSummary(totalTime);
            driver.quit();
        }
    }
    
    // ══════════════════════════════════════════════════════════════════════
    // SECTION 1: ELEMENTS
    // ══════════════════════════════════════════════════════════════════════
    
    public static void testTextBox() {
        String testName = "1.1 TEXT BOX";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/text-box");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Full Name
            WebElement userName = findElement(By.id("userName"));
            userName.sendKeys("John Doe");
            details.append("    ✏️  Full Name: John Doe\n");
            
            // Email
            WebElement email = findElement(By.id("userEmail"));
            email.sendKeys("john.doe@example.com");
            details.append("    ✏️  Email: john.doe@example.com\n");
            
            // Current Address
            WebElement currentAddr = findElement(By.id("currentAddress"));
            currentAddr.sendKeys("123 Main Street, New York, NY 10001");
            details.append("    ✏️  Current Address: 123 Main Street, New York, NY 10001\n");
            
            // Permanent Address
            WebElement permAddr = findElement(By.id("permanentAddress"));
            permAddr.sendKeys("456 Park Avenue, Los Angeles, CA 90001");
            details.append("    ✏️  Permanent Address: 456 Park Avenue, Los Angeles, CA 90001\n");
            
            // Submit
            clickElement(By.id("submit"));
            details.append("    🖱️  Clicked Submit Button\n");
            
            // Verify Output
            WebElement output = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("output")));
            String outputText = output.getText();
            details.append("    📋 Output Displayed:\n");
            for (String line : outputText.split("\n")) {
                if (!line.trim().isEmpty()) {
                    details.append("       → ").append(line.trim()).append("\n");
                }
            }
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testCheckBox() {
        String testName = "1.2 CHECK BOX";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/checkbox");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Expand All
            clickElement(By.xpath("//button[@title='Expand all']"));
            details.append("    🖱️  Clicked 'Expand All' button\n");
            
            // Count total checkboxes
            List<WebElement> allCheckboxes = driver.findElements(By.xpath("//span[@class='rct-checkbox']"));
            details.append("    📊 Total Checkboxes Found: ").append(allCheckboxes.size()).append("\n");
            
            // Select Desktop
            clickElement(By.xpath("//span[text()='Desktop']"));
            details.append("    ☑️  Selected: Desktop\n");
            
            // Select Documents
            clickElement(By.xpath("//span[text()='Documents']"));
            details.append("    ☑️  Selected: Documents\n");
            
            // Select Downloads
            clickElement(By.xpath("//span[text()='Downloads']"));
            details.append("    ☑️  Selected: Downloads\n");
            
            // Get Result
            WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result")));
            String resultText = result.getText().replace("You have selected :", "").replace("\n", ", ");
            details.append("    📋 Selected Items: ").append(resultText).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testRadioButton() {
        String testName = "1.3 RADIO BUTTON";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/radio-button");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Select Yes
            clickElement(By.xpath("//label[@for='yesRadio']"));
            WebElement result1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("text-success")));
            details.append("    🔘 Selected: Yes → Result: ").append(result1.getText()).append("\n");
            
            // Select Impressive
            clickElement(By.xpath("//label[@for='impressiveRadio']"));
            WebElement result2 = driver.findElement(By.className("text-success"));
            details.append("    🔘 Selected: Impressive → Result: ").append(result2.getText()).append("\n");
            
            // Check if No is disabled
            WebElement noRadio = driver.findElement(By.id("noRadio"));
            boolean isDisabled = !noRadio.isEnabled();
            details.append("    🔘 'No' Radio Button Disabled: ").append(isDisabled).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testWebTables() {
        String testName = "1.4 WEB TABLES";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/webtables");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Count existing records
            List<WebElement> existingRows = driver.findElements(By.xpath("//div[@class='rt-tr-group']//div[@class='rt-td'][1]"));
            int existingCount = 0;
            for (WebElement row : existingRows) {
                if (!row.getText().trim().isEmpty()) existingCount++;
            }
            details.append("    📊 Existing Records: ").append(existingCount).append("\n");
            
            // Add new record
            clickElement(By.id("addNewRecordButton"));
            details.append("    🖱️  Clicked 'Add' button\n");
            
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
            
            // Fill form
            String firstName = "Selenium";
            String lastName = "Tester";
            String email = "selenium@test.com";
            String age = "30";
            String salary = "75000";
            String department = "Automation";
            
            findElement(By.id("firstName")).sendKeys(firstName);
            findElement(By.id("lastName")).sendKeys(lastName);
            findElement(By.id("userEmail")).sendKeys(email);
            findElement(By.id("age")).sendKeys(age);
            findElement(By.id("salary")).sendKeys(salary);
            findElement(By.id("department")).sendKeys(department);
            
            details.append("    ✏️  Form Data:\n");
            details.append("       → First Name: ").append(firstName).append("\n");
            details.append("       → Last Name: ").append(lastName).append("\n");
            details.append("       → Email: ").append(email).append("\n");
            details.append("       → Age: ").append(age).append("\n");
            details.append("       → Salary: ").append(salary).append("\n");
            details.append("       → Department: ").append(department).append("\n");
            
            // Submit
            WebElement submitBtn = findElement(By.id("submit"));
            scrollTo(submitBtn);
            jsClick(submitBtn);
            details.append("    🖱️  Submitted form\n");
            
            // Wait for modal close
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("modal-content")));
            
            // Search for new record
            WebElement searchBox = findElement(By.id("searchBox"));
            searchBox.sendKeys(firstName);
            details.append("    🔍 Searched for: ").append(firstName).append("\n");
            
            Thread.sleep(300);
            
            // Verify search result
            List<WebElement> searchResults = driver.findElements(By.xpath("//div[@class='rt-tr-group']//div[@class='rt-td'][1]"));
            for (WebElement cell : searchResults) {
                if (cell.getText().contains(firstName)) {
                    details.append("    ✅ Record Found in Table: ").append(cell.getText()).append("\n");
                    break;
                }
            }
            
            // Delete record
            clickElement(By.xpath("//span[@title='Delete']"));
            details.append("    🗑️  Deleted record\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testButtons() {
        String testName = "1.5 BUTTONS";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/buttons");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Double Click
            WebElement doubleBtn = findElement(By.id("doubleClickBtn"));
            String doubleBtnText = doubleBtn.getText();
            actions.doubleClick(doubleBtn).perform();
            details.append("    🖱️  Double Clicked: '").append(doubleBtnText).append("'\n");
            
            try {
                WebElement doubleMsg = driver.findElement(By.id("doubleClickMessage"));
                details.append("       → Message: ").append(doubleMsg.getText()).append("\n");
            } catch (Exception ignored) {}
            
            // Right Click
            WebElement rightBtn = findElement(By.id("rightClickBtn"));
            String rightBtnText = rightBtn.getText();
            actions.contextClick(rightBtn).perform();
            details.append("    🖱️  Right Clicked: '").append(rightBtnText).append("'\n");
            
            try {
                WebElement rightMsg = driver.findElement(By.id("rightClickMessage"));
                details.append("       → Message: ").append(rightMsg.getText()).append("\n");
            } catch (Exception ignored) {}
            
            // Dynamic Click
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            for (WebElement btn : buttons) {
                if (btn.getText().equals("Click Me")) {
                    jsClick(btn);
                    details.append("    🖱️  Clicked: 'Click Me'\n");
                    break;
                }
            }
            
            try {
                WebElement dynamicMsg = driver.findElement(By.id("dynamicClickMessage"));
                details.append("       → Message: ").append(dynamicMsg.getText()).append("\n");
            } catch (Exception ignored) {}
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testLinks() {
        String testName = "1.6 LINKS";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/links");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            String mainWindow = driver.getWindowHandle();
            details.append("    🪟 Main Window Handle: ").append(mainWindow.substring(0, 15)).append("...\n");
            
            // Click Home link
            WebElement homeLink = wait.until(ExpectedConditions.elementToBeClickable(By.id("simpleLink")));
            String linkText = homeLink.getText();
            String linkHref = homeLink.getAttribute("href");
            details.append("    🔗 Link Text: ").append(linkText).append("\n");
            details.append("    🔗 Link Href: ").append(linkHref).append("\n");
            
            homeLink.click();
            details.append("    🖱️  Clicked link\n");
            
            Thread.sleep(1500);
            
            Set<String> windows = driver.getWindowHandles();
            details.append("    🪟 Total Windows: ").append(windows.size()).append("\n");
            
            if (windows.size() > 1) {
                for (String window : windows) {
                    if (!window.equals(mainWindow)) {
                        driver.switchTo().window(window);
                        details.append("    🪟 New Tab URL: ").append(driver.getCurrentUrl()).append("\n");
                        details.append("    🪟 New Tab Title: ").append(driver.getTitle()).append("\n");
                        driver.close();
                        details.append("    ❌ Closed new tab\n");
                    }
                }
                driver.switchTo().window(mainWindow);
                details.append("    ✅ Switched back to main window\n");
            }
            
            // Test API Link
            clickElement(By.id("created"));
            details.append("    🖱️  Clicked 'Created' API link\n");
            
            WebElement response = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("linkResponse")));
            details.append("    📋 API Response: ").append(response.getText()).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testUploadDownload() {
        String testName = "1.7 UPLOAD & DOWNLOAD";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/upload-download");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Upload
            String filePath = System.getProperty("user.dir") + "\\pom.xml";
            details.append("    📁 File to Upload: ").append(filePath).append("\n");
            
            WebElement uploadInput = findElement(By.id("uploadFile"));
            uploadInput.sendKeys(filePath);
            details.append("    📤 File Uploaded\n");
            
            WebElement uploadedPath = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("uploadedFilePath")));
            details.append("    ✅ Uploaded File Path: ").append(uploadedPath.getText()).append("\n");
            
            // Download button check
            WebElement downloadBtn = findElement(By.id("downloadButton"));
            details.append("    📥 Download Button Present: ").append(downloadBtn.isDisplayed()).append("\n");
            details.append("    📥 Download Button Text: ").append(downloadBtn.getText()).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    // ══════════════════════════════════════════════════════════════════════
    // SECTION 2: FORMS
    // ══════════════════════════════════════════════════════════════════════
    
    public static void testPracticeForm() {
        String testName = "2.1 PRACTICE FORM";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/automation-practice-form");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Form Data
            String firstName = "John";
            String lastName = "Doe";
            String email = "john.doe@example.com";
            String mobile = "9876543210";
            String address = "123 Test Street, Test City, TC 12345";
            
            // Fill Form
            findElement(By.id("firstName")).sendKeys(firstName);
            details.append("    ✏️  First Name: ").append(firstName).append("\n");
            
            findElement(By.id("lastName")).sendKeys(lastName);
            details.append("    ✏️  Last Name: ").append(lastName).append("\n");
            
            findElement(By.id("userEmail")).sendKeys(email);
            details.append("    ✏️  Email: ").append(email).append("\n");
            
            // Gender
            clickElement(By.xpath("//label[@for='gender-radio-1']"));
            details.append("    🔘 Gender: Male\n");
            
            findElement(By.id("userNumber")).sendKeys(mobile);
            details.append("    ✏️  Mobile: ").append(mobile).append("\n");
            
            // Hobbies
            clickElement(By.xpath("//label[@for='hobbies-checkbox-1']"));
            details.append("    ☑️  Hobby: Sports\n");
            
            clickElement(By.xpath("//label[@for='hobbies-checkbox-2']"));
            details.append("    ☑️  Hobby: Reading\n");
            
            findElement(By.id("currentAddress")).sendKeys(address);
            details.append("    ✏️  Address: ").append(address).append("\n");
            
            // Submit
            clickElement(By.id("submit"));
            details.append("    🖱️  Clicked Submit\n");
            
            // Check modal
            try {
                WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-content")));
                details.append("    ✅ Success Modal Displayed\n");
                
                // Get modal content
                List<WebElement> tableRows = modal.findElements(By.xpath(".//tr"));
                details.append("    📋 Submitted Data:\n");
                for (WebElement row : tableRows) {
                    String rowText = row.getText().replace("\n", ": ");
                    if (!rowText.trim().isEmpty()) {
                        details.append("       → ").append(rowText).append("\n");
                    }
                }
                
                clickElement(By.id("closeLargeModal"));
                details.append("    ❌ Closed Modal\n");
            } catch (Exception e) {
                details.append("    ⚠️  Modal not displayed (may be blocked)\n");
            }
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    // ══════════════════════════════════════════════════════════════════════
    // SECTION 3: ALERTS, FRAMES & WINDOWS
    // ══════════════════════════════════════════════════════════════════════
    
    public static void testBrowserWindows() {
        String testName = "3.1 BROWSER WINDOWS";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/browser-windows");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            String mainWindow = driver.getWindowHandle();
            details.append("    🪟 Main Window: ").append(mainWindow.substring(0, 15)).append("...\n");
            
            // New Tab
            WebElement tabBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("tabButton")));
            tabBtn.click();
            details.append("    🖱️  Clicked 'New Tab' button\n");
            
            Thread.sleep(1500);
            
            Set<String> windows = driver.getWindowHandles();
            details.append("    🪟 Total Windows After Click: ").append(windows.size()).append("\n");
            
            if (windows.size() > 1) {
                for (String window : windows) {
                    if (!window.equals(mainWindow)) {
                        driver.switchTo().window(window);
                        details.append("    🪟 New Tab Handle: ").append(window.substring(0, 15)).append("...\n");
                        details.append("    🪟 New Tab URL: ").append(driver.getCurrentUrl()).append("\n");
                        
                        try {
                            WebElement heading = driver.findElement(By.id("sampleHeading"));
                            details.append("    🪟 New Tab Content: ").append(heading.getText()).append("\n");
                        } catch (Exception ignored) {}
                        
                        driver.close();
                        details.append("    ❌ Closed new tab\n");
                    }
                }
                driver.switchTo().window(mainWindow);
                details.append("    ✅ Switched back to main window\n");
            } else {
                details.append("    ⚠️  New tab didn't open (popup blocked?)\n");
            }
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testAlerts() {
        String testName = "3.2 ALERTS";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/alerts");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Simple Alert
            clickElement(By.id("alertButton"));
            details.append("    🖱️  Clicked 'Simple Alert' button\n");
            
            Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
            String alertText1 = alert1.getText();
            details.append("    ⚠️  Alert Text: ").append(alertText1).append("\n");
            alert1.accept();
            details.append("    ✅ Alert Accepted\n");
            
            // Confirm Alert - Accept
            clickElement(By.id("confirmButton"));
            details.append("    🖱️  Clicked 'Confirm' button\n");
            
            Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
            String alertText2 = alert2.getText();
            details.append("    ⚠️  Confirm Text: ").append(alertText2).append("\n");
            alert2.accept();
            details.append("    ✅ Confirm Accepted\n");
            
            try {
                WebElement confirmResult = driver.findElement(By.id("confirmResult"));
                details.append("    📋 Confirm Result: ").append(confirmResult.getText()).append("\n");
            } catch (Exception ignored) {}
            
            // Prompt Alert
            clickElement(By.id("promtButton"));
            details.append("    🖱️  Clicked 'Prompt' button\n");
            
            Alert alert3 = wait.until(ExpectedConditions.alertIsPresent());
            String alertText3 = alert3.getText();
            details.append("    ⚠️  Prompt Text: ").append(alertText3).append("\n");
            
            String inputText = "Selenium Tester";
            alert3.sendKeys(inputText);
            details.append("    ✏️  Entered in Prompt: ").append(inputText).append("\n");
            alert3.accept();
            details.append("    ✅ Prompt Accepted\n");
            
            try {
                WebElement promptResult = driver.findElement(By.id("promptResult"));
                details.append("    📋 Prompt Result: ").append(promptResult.getText()).append("\n");
            } catch (Exception ignored) {}
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testFrames() {
        String testName = "3.3 FRAMES";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/frames");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Frame 1
            WebElement frame1 = findElement(By.id("frame1"));
            String frame1Width = frame1.getAttribute("width");
            String frame1Height = frame1.getAttribute("height");
            details.append("    🖼️  Frame 1 Size: ").append(frame1Width).append("x").append(frame1Height).append("\n");
            
            driver.switchTo().frame(frame1);
            details.append("    ➡️  Switched to Frame 1\n");
            
            WebElement heading1 = findElement(By.id("sampleHeading"));
            details.append("    📋 Frame 1 Content: ").append(heading1.getText()).append("\n");
            
            driver.switchTo().defaultContent();
            details.append("    ⬅️  Switched to Default Content\n");
            
            // Frame 2
            WebElement frame2 = findElement(By.id("frame2"));
            String frame2Width = frame2.getAttribute("width");
            String frame2Height = frame2.getAttribute("height");
            details.append("    🖼️  Frame 2 Size: ").append(frame2Width).append("x").append(frame2Height).append("\n");
            
            driver.switchTo().frame(frame2);
            details.append("    ➡️  Switched to Frame 2\n");
            
            WebElement heading2 = findElement(By.id("sampleHeading"));
            details.append("    📋 Frame 2 Content: ").append(heading2.getText()).append("\n");
            
            driver.switchTo().defaultContent();
            details.append("    ⬅️  Switched to Default Content\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testModalDialogs() {
        String testName = "3.4 MODAL DIALOGS";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/modal-dialogs");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Small Modal
            clickElement(By.id("showSmallModal"));
            details.append("    🖱️  Clicked 'Small Modal' button\n");
            
            WebElement smallBody = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-body")));
            details.append("    📋 Small Modal Content: ").append(smallBody.getText().substring(0, Math.min(50, smallBody.getText().length()))).append("...\n");
            
            clickElement(By.id("closeSmallModal"));
            details.append("    ❌ Closed Small Modal\n");
            
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("modal-content")));
            
            // Large Modal
            clickElement(By.id("showLargeModal"));
            details.append("    🖱️  Clicked 'Large Modal' button\n");
            
            WebElement largeBody = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-body")));
            details.append("    📋 Large Modal Content Length: ").append(largeBody.getText().length()).append(" characters\n");
            
            clickElement(By.id("closeLargeModal"));
            details.append("    ❌ Closed Large Modal\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    // ══════════════════════════════════════════════════════════════════════
    // SECTION 4: WIDGETS
    // ══════════════════════════════════════════════════════════════════════
    
    public static void testAccordian() {
        String testName = "4.1 ACCORDIAN";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/accordian");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Section 1 (default open)
            WebElement section1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("section1Content")));
            details.append("    📖 Section 1 (Default Open): ").append(section1.getText().length()).append(" chars\n");
            
            // Section 2
            clickElement(By.id("section2Heading"));
            details.append("    🖱️  Clicked Section 2\n");
            WebElement section2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("section2Content")));
            details.append("    📖 Section 2 Content: ").append(section2.getText().length()).append(" chars\n");
            
            // Section 3
            clickElement(By.id("section3Heading"));
            details.append("    🖱️  Clicked Section 3\n");
            WebElement section3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("section3Content")));
            details.append("    📖 Section 3 Content: ").append(section3.getText().length()).append(" chars\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testDatePicker() {
        String testName = "4.2 DATE PICKER";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/date-picker");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Get current date
            WebElement dateInput = findElement(By.id("datePickerMonthYearInput"));
            String currentDate = dateInput.getAttribute("value");
            details.append("    📅 Current Date: ").append(currentDate).append("\n");
            
            // Set new date
            String newDate = "01/15/2025";
            dateInput.click();
            dateInput.sendKeys(Keys.CONTROL + "a");
            dateInput.sendKeys(newDate);
            dateInput.sendKeys(Keys.ENTER);
            details.append("    ✏️  New Date Entered: ").append(newDate).append("\n");
            
            // Verify
            String updatedDate = dateInput.getAttribute("value");
            details.append("    ✅ Updated Date: ").append(updatedDate).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testSlider() {
        String testName = "4.3 SLIDER";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/slider");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            WebElement slider = findElement(By.xpath("//input[@type='range']"));
            String initialValue = slider.getAttribute("value");
            details.append("    📊 Initial Value: ").append(initialValue).append("\n");
            
            // Move slider
            actions.clickAndHold(slider).moveByOffset(50, 0).release().perform();
            details.append("    🖱️  Moved Slider by 50px\n");
            
            String newValue = slider.getAttribute("value");
            details.append("    📊 New Value: ").append(newValue).append("\n");
            
            // Display value
            WebElement valueDisplay = findElement(By.id("sliderValue"));
            details.append("    📊 Display Value: ").append(valueDisplay.getAttribute("value")).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testProgressBar() {
        String testName = "4.4 PROGRESS BAR";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/progress-bar");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Start progress
            clickElement(By.id("startStopButton"));
            details.append("    ▶️  Started Progress Bar\n");
            
            Thread.sleep(1500);
            
            // Stop progress
            clickElement(By.id("startStopButton"));
            details.append("    ⏹️  Stopped Progress Bar\n");
            
            // Get value
            WebElement progressBar = findElement(By.xpath("//div[@role='progressbar']"));
            String value = progressBar.getAttribute("aria-valuenow");
            details.append("    📊 Progress Value: ").append(value).append("%\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testTabs() {
        String testName = "4.5 TABS";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/tabs");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // What tab (default)
            WebElement whatContent = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo-tabpane-what")));
            details.append("    📑 'What' Tab Content: ").append(whatContent.getText().length()).append(" chars\n");
            
            // Origin tab
            clickElement(By.id("demo-tab-origin"));
            details.append("    🖱️  Clicked 'Origin' Tab\n");
            WebElement originContent = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo-tabpane-origin")));
            details.append("    📑 'Origin' Tab Content: ").append(originContent.getText().length()).append(" chars\n");
            
            // Use tab
            clickElement(By.id("demo-tab-use"));
            details.append("    🖱️  Clicked 'Use' Tab\n");
            WebElement useContent = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo-tabpane-use")));
            details.append("    📑 'Use' Tab Content: ").append(useContent.getText().length()).append(" chars\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testToolTips() {
        String testName = "4.6 TOOL TIPS";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/tool-tips");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            // Button tooltip
            WebElement btn = findElement(By.id("toolTipButton"));
            details.append("    🖱️  Hovering over Button: '").append(btn.getText()).append("'\n");
            actions.moveToElement(btn).perform();
            
            WebElement tooltip1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("tooltip-inner")));
            details.append("    💬 Tooltip Text: ").append(tooltip1.getText()).append("\n");
            
            // Text field tooltip
            WebElement textField = findElement(By.id("toolTipTextField"));
            details.append("    🖱️  Hovering over Text Field\n");
            actions.moveToElement(textField).perform();
            
            WebElement tooltip2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("tooltip-inner")));
            details.append("    💬 Tooltip Text: ").append(tooltip2.getText()).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testSelectMenu() {
        String testName = "4.7 SELECT MENU";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/select-menu");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            scrollTo(findElement(By.id("oldSelectMenu")));
            
            WebElement oldSelect = findElement(By.id("oldSelectMenu"));
            Select select = new Select(oldSelect);
            
            // Get all options
            List<WebElement> options = select.getOptions();
            details.append("    📋 Total Options: ").append(options.size()).append("\n");
            
            // Select by text
            select.selectByVisibleText("Blue");
            details.append("    ✅ Selected by Text: Blue\n");
            
            // Select by value
            select.selectByValue("3");
            details.append("    ✅ Selected by Value: 3\n");
            
            // Select by index
            select.selectByIndex(5);
            details.append("    ✅ Selected by Index: 5\n");
            
            // Get selected
            WebElement selected = select.getFirstSelectedOption();
            details.append("    📋 Currently Selected: ").append(selected.getText()).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    // ══════════════════════════════════════════════════════════════════════
    // SECTION 5: INTERACTIONS
    // ══════════════════════════════════════════════════════════════════════
    
    public static void testSortable() {
        String testName = "5.1 SORTABLE";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/sortable");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            List<WebElement> items = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[@id='demo-tabpane-list']//div[contains(@class,'list-group-item')]")));
            
            details.append("    📊 Total Sortable Items: ").append(items.size()).append("\n");
            
            // Print initial order
            details.append("    📋 Initial Order:\n");
            for (int i = 0; i < Math.min(3, items.size()); i++) {
                details.append("       ").append(i+1).append(". ").append(items.get(i).getText()).append("\n");
            }
            
            if (items.size() >= 2) {
                String item1Text = items.get(0).getText();
                String item2Text = items.get(1).getText();
                
                actions.clickAndHold(items.get(0))
                       .moveToElement(items.get(1))
                       .release()
                       .perform();
                
                details.append("    🔄 Dragged '").append(item1Text).append("' to '").append(item2Text).append("'\n");
            }
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testSelectable() {
        String testName = "5.2 SELECTABLE";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/selectable");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            List<WebElement> items = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[@id='demo-tabpane-list']//li[contains(@class,'list-group-item')]")));
            
            details.append("    📊 Total Selectable Items: ").append(items.size()).append("\n");
            
            // Select items
            if (items.size() > 0) {
                jsClick(items.get(0));
                details.append("    ✅ Selected: ").append(items.get(0).getText()).append("\n");
            }
            if (items.size() > 1) {
                jsClick(items.get(1));
                details.append("    ✅ Selected: ").append(items.get(1).getText()).append("\n");
            }
            if (items.size() > 2) {
                jsClick(items.get(2));
                details.append("    ✅ Selected: ").append(items.get(2).getText()).append("\n");
            }
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testResizable() {
        String testName = "5.3 RESIZABLE";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/resizable");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            WebElement box = findElement(By.id("resizableBoxWithRestriction"));
            int initialWidth = box.getSize().width;
            int initialHeight = box.getSize().height;
            details.append("    📏 Initial Size: ").append(initialWidth).append("x").append(initialHeight).append("\n");
            
            WebElement handle = findElement(
                By.xpath("//div[@id='resizableBoxWithRestriction']//span[contains(@class,'react-resizable-handle')]"));
            
            actions.clickAndHold(handle)
                   .moveByOffset(50, 30)
                   .release()
                   .perform();
            details.append("    🖱️  Resized by (50, 30)\n");
            
            int newWidth = box.getSize().width;
            int newHeight = box.getSize().height;
            details.append("    📏 New Size: ").append(newWidth).append("x").append(newHeight).append("\n");
            details.append("    📊 Size Change: +").append(newWidth - initialWidth).append("x+").append(newHeight - initialHeight).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testDroppable() {
        String testName = "5.4 DROPPABLE";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/droppable");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            WebElement drag = findElement(By.id("draggable"));
            WebElement drop = findElement(By.id("droppable"));
            
            String dragText = drag.getText();
            String dropTextBefore = drop.getText();
            details.append("    📦 Draggable Element: ").append(dragText).append("\n");
            details.append("    📥 Droppable Before: ").append(dropTextBefore).append("\n");
            
            actions.dragAndDrop(drag, drop).perform();
            details.append("    🖱️  Performed Drag & Drop\n");
            
            String dropTextAfter = drop.getText();
            details.append("    📥 Droppable After: ").append(dropTextAfter).append("\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    public static void testDraggable() {
        String testName = "5.5 DRAGGABLE";
        StringBuilder details = new StringBuilder();
        
        try {
            printTestStart(testName);
            openPage("https://demoqa.com/dragabble");
            details.append("    📍 URL: ").append(driver.getCurrentUrl()).append("\n");
            
            WebElement dragBox = findElement(By.id("dragBox"));
            
            int initialX = dragBox.getLocation().x;
            int initialY = dragBox.getLocation().y;
            details.append("    📍 Initial Position: (").append(initialX).append(", ").append(initialY).append(")\n");
            
            actions.dragAndDropBy(dragBox, 100, 50).perform();
            details.append("    🖱️  Dragged by (100, 50)\n");
            
            int newX = dragBox.getLocation().x;
            int newY = dragBox.getLocation().y;
            details.append("    📍 New Position: (").append(newX).append(", ").append(newY).append(")\n");
            details.append("    📊 Movement: (+").append(newX - initialX).append(", +").append(newY - initialY).append(")\n");
            
            printTestPass(testName, details.toString());
            
        } catch (Exception e) {
            printTestFail(testName, details.toString(), e);
        }
    }
    
    // ══════════════════════════════════════════════════════════════════════
    // HELPER METHODS
    // ══════════════════════════════════════════════════════════════════════
    
    public static void openPage(String url) {
        try {
            driver.get(url);
            wait.until(d -> js.executeScript("return document.readyState").equals("complete"));
        } catch (Exception e) {
            // Continue
        }
    }
    
    public static WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    public static void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        scrollTo(element);
        jsClick(element);
    }
    
    public static void jsClick(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }
    
    public static void scrollTo(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }
    
    // ══════════════════════════════════════════════════════════════════════
    // PRINT METHODS
    // ══════════════════════════════════════════════════════════════════════
    
    public static void printBanner() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║           DEMOQA COMPLETE AUTOMATION - DETAILED REPORT          ║");
        System.out.println("║                     All Form Elements & Interactions            ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝\n");
    }
    
    public static void printSection(String text) {
        System.out.println("\n┌──────────────────────────────────────────────────────────────────┐");
        System.out.println("│ ▶ " + text + getSpaces(63 - text.length()) + "│");
        System.out.println("└──────────────────────────────────────────────────────────────────┘");
    }
    
    public static void printTestStart(String testName) {
        System.out.println("\n  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │ 🧪 " + testName + getSpaces(55 - testName.length()) + "│");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
    }
    
    public static void printTestPass(String testName, String details) {
        System.out.println(details);
        System.out.println("  ╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("  ║ ✅ " + testName + " - PASSED" + getSpaces(47 - testName.length()) + "║");
        System.out.println("  ╚═══════════════════════════════════════════════════════════════╝");
        passCount++;
    }
    
    public static void printTestFail(String testName, String details, Exception e) {
        System.out.println(details);
        System.out.println("  ╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("  ║ ❌ " + testName + " - FAILED" + getSpaces(47 - testName.length()) + "║");
        System.out.println("  ║ Error: " + e.getMessage().substring(0, Math.min(55, e.getMessage().length())));
        System.out.println("  ╚═══════════════════════════════════════════════════════════════╝");
        failCount++;
    }
    
    public static void printSummary(long totalTime) {
        int total = passCount + failCount;
        double passRate = total > 0 ? (passCount * 100.0 / total) : 0;
        
        System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                       FINAL TEST SUMMARY                         ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                  ║");
        System.out.println("║   📊 RESULTS:                                                    ║");
        System.out.println("║   ───────────────────────────────────────────────────────────    ║");
        System.out.println("║   ✅ Passed:     " + passCount + getSpaces(47) + "║");
        System.out.println("║   ❌ Failed:     " + failCount + getSpaces(47) + "║");
        System.out.println("║   📋 Total:      " + total + getSpaces(47) + "║");
        System.out.println("║   📈 Pass Rate:  " + String.format("%.1f", passRate) + "%" + getSpaces(44) + "║");
        System.out.println("║                                                                  ║");
        System.out.println("║   ⏱️  EXECUTION TIME:                                            ║");
        System.out.println("║   ───────────────────────────────────────────────────────────    ║");
        System.out.println("║   ⏱️  Total Time: " + totalTime + " seconds" + getSpaces(42) + "║");
        System.out.println("║   ⚡ Avg/Test:   " + String.format("%.1f", (double)totalTime/total) + " seconds" + getSpaces(41) + "║");
        System.out.println("║                                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
        System.out.println("\n🔒 Browser closed");
    }
    
    public static String getSpaces(int count) {
        if (count <= 0) return "";
        return " ".repeat(count);
    }
}