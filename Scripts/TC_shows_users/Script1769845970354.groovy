import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.RequestObject
import groovy.json.JsonSlurper

// Create and configure RequestObject
RequestObject request = new RequestObject()
request.setRestRequestMethod("GET")
request.setRestUrl("https://dummyjson.com/users")

// Kirim request
def response = WS.sendRequest(request)

// Verifikasi status code
WS.verifyResponseStatusCode(response, 200)

// Parse JSON response
def jsonResponse = new JsonSlurper().parseText(response.getResponseText())
def users = jsonResponse.users

// Verifikasi total users (208) dan ukuran array (30, default limit)
WS.verifyEqual(jsonResponse.total, 208)
WS.verifyEqual(users.size(), 30)

// Loop dan tampilkan setiap user
users.each { user ->
    println("User ID: ${user.id}, Name: ${user.firstName} ${user.lastName}, Email: ${user.email}")
}