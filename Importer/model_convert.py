import torch
import torch.onnx
import onnx
from onnx_tf.backend import prepare
import tensorflow as tf
import torchvision.models as models

# Load your pre-trained PyTorch model
model = "E:\\pkmn-dex-backend\\Importer\\model.pth"
fullModel = models.resnet18(pretrained=True)

fullModel.load_state_dict(torch.load(fullModel, map_location=torch.device('cpu')))
fullModel.eval()

# Define dummy input to the model. Adjust the size according to your model's requirements
dummy_input = torch.randn(1, 3, 224, 224)

# Export the model
torch.onnx.export(model, dummy_input, "model.onnx", export_params=True, opset_version=11,
                  input_names=['input'], output_names=['output'])

# Load the ONNX model
model = onnx.load("model.onnx")

# Convert
tf_rep = prepare(model)

# Save the converted TensorFlow model
tf_rep.export_graph("model_tf")
