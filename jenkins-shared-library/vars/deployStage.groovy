def call(String branchName) {
    echo "Executing DEPLOY Stage using Shared Library"

    if (branchName == "master") {
        echo "This is MASTER branch -> Deploying to PRODUCTION (echo only)"
    }
    else if (branchName == "dev") {
        echo "This is DEV branch -> Deploying to QA environment (echo only)"
    }
    else if (branchName.startsWith("feature/")) {
        echo "This is FEATURE branch -> Deploying PREVIEW environment (echo only)"
    }
    else {
        echo "Unknown branch -> Deploying GENERIC environment (echo only)"
    }
}
